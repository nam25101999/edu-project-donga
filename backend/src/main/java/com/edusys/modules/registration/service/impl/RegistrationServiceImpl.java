package com.edusys.modules.registration.service.impl;

import com.edusys.modules.registration.dto.request.CourseRegistrationRequest;
import com.edusys.modules.registration.dto.response.CourseRegistrationResponse;
import com.edusys.modules.registration.entity.CourseRegistration;
import com.edusys.modules.registration.entity.RegistrationPeriod;
import com.edusys.modules.registration.mapper.CourseRegistrationMapper;
import com.edusys.modules.registration.repository.CourseRegistrationRepository;
import com.edusys.modules.registration.repository.RegistrationPeriodRepository;
import com.edusys.modules.registration.service.RegistrationService;
import com.edusys.modules.scheduling.entity.CourseSection;
import com.edusys.modules.scheduling.entity.StudentCourseSection;
import com.edusys.modules.scheduling.repository.CourseSectionRepository;
import com.edusys.modules.scheduling.repository.StudentCourseSectionRepository;
import com.edusys.modules.students.entity.Student;
import com.edusys.modules.students.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {

    private final CourseRegistrationRepository registrationRepository;
    private final RegistrationPeriodRepository registrationPeriodRepository;
    private final CourseSectionRepository courseSectionRepository;
    private final StudentCourseSectionRepository enrolmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRegistrationMapper registrationMapper;

    @Override
    public List<CourseRegistrationResponse> getStudentRegistrations(UUID studentId) {
        return registrationRepository.findByStudentId(studentId).stream()
                .map(registrationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseRegistrationResponse registerCourse(CourseRegistrationRequest request) {
        // 1. Basic validation
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        CourseSection section = courseSectionRepository.findById(request.getCourseSectionId())
                .orElseThrow(() -> new EntityNotFoundException("Course Section not found"));
        RegistrationPeriod period = registrationPeriodRepository.findById(request.getRegistrationPeriodId())
                .orElseThrow(() -> new EntityNotFoundException("Registration Period not found"));

        // 2. Validate time window
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(period.getStartTime()) || now.isAfter(period.getEndTime())) {
            throw new RuntimeException("Registration period is not open at this time");
        }

        // 3. Validate Section capacity (Simple check)
        // Note: Real world would use pessimistic locking or specialized count query
        long currentEnrolments = enrolmentRepository.findByCourseSectionId(section.getId()).size();
        if (section.getMaxStudents() != null && currentEnrolments >= section.getMaxStudents()) {
            throw new RuntimeException("Course section is full");
        }

        // 4. Create Registration Transaction
        CourseRegistration registration = registrationMapper.toEntity(request);
        registration.setStudent(student);
        registration.setCourseSection(section);
        registration.setRegistrationPeriod(period);
        registration.setRegisteredAt(now);
        registration.setStatus(1); // SUCCESS
        
        registration = registrationRepository.save(registration);

        // 5. Create Enrolment Record (StudentCourseSection)
        StudentCourseSection enrolment = StudentCourseSection.builder()
                .student(student)
                .courseSection(section)
                .status("REGISTERED")
                .registeredAt(now)
                .build();
        enrolmentRepository.save(enrolment);

        return registrationMapper.toResponse(registration);
    }

    @Override
    @Transactional
    public void cancelRegistration(UUID registrationId) {
        CourseRegistration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new EntityNotFoundException("Registration not found"));
        
        // Find corresponding enrolment
        List<StudentCourseSection> enrolments = enrolmentRepository.findByStudentId(registration.getStudent().getId());
        enrolments.stream()
                .filter(e -> e.getCourseSection().getId().equals(registration.getCourseSection().getId()))
                .findFirst()
                .ifPresent(enrolmentRepository::delete);

        registrationRepository.delete(registration);
    }
}
