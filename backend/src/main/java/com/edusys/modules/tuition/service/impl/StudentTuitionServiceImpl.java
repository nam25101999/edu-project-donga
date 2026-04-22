package com.edusys.modules.tuition.service.impl;

import com.edusys.modules.registration.entity.CourseRegistration;
import com.edusys.modules.registration.repository.CourseRegistrationRepository;
import com.edusys.modules.scheduling.entity.Semester;
import com.edusys.modules.scheduling.repository.SemesterRepository;
import com.edusys.modules.students.entity.Student;
import com.edusys.modules.students.repository.StudentRepository;
import com.edusys.modules.tuition.dto.request.StudentTuitionRequest;
import com.edusys.modules.tuition.dto.response.StudentTuitionResponse;
import com.edusys.modules.tuition.entity.StudentTuition;
import com.edusys.modules.tuition.entity.TuitionFee;
import com.edusys.modules.tuition.mapper.StudentTuitionMapper;
import com.edusys.modules.tuition.repository.StudentTuitionRepository;
import com.edusys.modules.tuition.repository.TuitionFeeRepository;
import com.edusys.modules.tuition.service.StudentTuitionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentTuitionServiceImpl implements StudentTuitionService {

    private final StudentTuitionRepository studentTuitionRepository;
    private final StudentRepository studentRepository;
    private final SemesterRepository semesterRepository;
    private final TuitionFeeRepository tuitionFeeRepository;
    private final CourseRegistrationRepository registrationRepository;
    private final StudentTuitionMapper studentTuitionMapper;

    @Override
    public List<StudentTuitionResponse> getByStudent(UUID studentId) {
        return studentTuitionRepository.findByStudentId(studentId).stream()
                .map(studentTuitionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentTuitionResponse getByStudentAndSemester(UUID studentId, UUID semesterId) {
        return studentTuitionRepository.findByStudentIdAndSemesterId(studentId, semesterId)
                .map(studentTuitionMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Tuition record not found for student/semester"));
    }

    @Override
    @Transactional
    public StudentTuitionResponse calculateTuition(UUID studentId, UUID semesterId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new EntityNotFoundException("Semester not found"));

        // 1. Get all registrations for this student in this semester
        List<CourseRegistration> registrations = registrationRepository.findByStudentIdAndCourseSectionSemesterId(studentId, semesterId);
        
        // 2. Sum credits
        int totalCredits = registrations.stream()
                .mapToInt(reg -> reg.getCourseSection().getCourse().getCredits())
                .sum();

        // 3. Find matching TuitionFee (Price per credit)
        // For simplicity, we find the first one matching the student's program (Major)
        List<TuitionFee> fees = tuitionFeeRepository.findByProgramId(student.getMajor().getId());
        if (fees.isEmpty()) {
            throw new RuntimeException("No tuition fee configuration found for major: " + student.getMajor().getName());
        }
        TuitionFee feeConfig = fees.get(0);

        // 4. Calculate amounts
        BigDecimal rawAmount = feeConfig.getPricePerCredit().multiply(new BigDecimal(totalCredits))
                .add(feeConfig.getBaseTuition());

        StudentTuition entity = studentTuitionRepository.findByStudentIdAndSemesterId(studentId, semesterId)
                .orElse(new StudentTuition());

        entity.setStudent(student);
        entity.setSemester(semester);
        entity.setTuitionFee(feeConfig);
        entity.setTotalCredits(totalCredits);
        entity.setRawAmount(rawAmount);
        
        if (entity.getScholarshipDeduction() == null) entity.setScholarshipDeduction(BigDecimal.ZERO);
        if (entity.getExemptionAmount() == null) entity.setExemptionAmount(BigDecimal.ZERO);
        if (entity.getPaidAmount() == null) entity.setPaidAmount(BigDecimal.ZERO);

        BigDecimal netAmount = rawAmount.subtract(entity.getScholarshipDeduction()).subtract(entity.getExemptionAmount());
        entity.setNetAmount(netAmount);
        entity.setDebtAmount(netAmount.subtract(entity.getPaidAmount()));
        entity.setStatus(calculateStatus(entity));

        return studentTuitionMapper.toResponse(studentTuitionRepository.save(entity));
    }

    @Override
    @Transactional
    public StudentTuitionResponse updateDeductions(UUID id, StudentTuitionRequest request) {
        StudentTuition entity = studentTuitionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tuition record not found"));

        if (request.getScholarshipDeduction() != null) entity.setScholarshipDeduction(request.getScholarshipDeduction());
        if (request.getExemptionAmount() != null) entity.setExemptionAmount(request.getExemptionAmount());
        if (request.getDeadline() != null) entity.setDeadline(request.getDeadline());

        BigDecimal netAmount = entity.getRawAmount().subtract(entity.getScholarshipDeduction()).subtract(entity.getExemptionAmount());
        entity.setNetAmount(netAmount);
        entity.setDebtAmount(netAmount.subtract(entity.getPaidAmount()));
        entity.setStatus(calculateStatus(entity));

        return studentTuitionMapper.toResponse(studentTuitionRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        StudentTuition entity = studentTuitionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tuition record not found"));
        studentTuitionRepository.delete(entity);
    }

    private int calculateStatus(StudentTuition entity) {
        if (entity.getPaidAmount().compareTo(BigDecimal.ZERO) == 0) return 0; // UNPAID
        if (entity.getPaidAmount().compareTo(entity.getNetAmount()) >= 0) return 2; // PAID
        return 1; // PARTIAL
    }
}
