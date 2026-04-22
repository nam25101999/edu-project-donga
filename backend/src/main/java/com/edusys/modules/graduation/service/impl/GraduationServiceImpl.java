package com.edusys.modules.graduation.service.impl;

import com.edusys.modules.academic.entity.TrainingProgram;
import com.edusys.modules.academic.repository.TrainingProgramRepository;
import com.edusys.modules.graduation.dto.*;
import com.edusys.modules.graduation.entity.GraduationCondition;
import com.edusys.modules.graduation.entity.GraduationResult;
import com.edusys.modules.graduation.mapper.GraduationConditionMapper;
import com.edusys.modules.graduation.mapper.GraduationResultMapper;
import com.edusys.modules.graduation.repository.GraduationConditionRepository;
import com.edusys.modules.graduation.repository.GraduationResultRepository;
import com.edusys.modules.graduation.service.GraduationService;
import com.edusys.modules.grading.entity.StudentSummary;
import com.edusys.modules.grading.repository.StudentSummaryRepository;
import com.edusys.modules.staff.entity.Employee;
import com.edusys.modules.staff.repository.EmployeeRepository;
import com.edusys.modules.students.entity.Student;
import com.edusys.modules.students.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GraduationServiceImpl implements GraduationService {

    private final GraduationConditionRepository conditionRepository;
    private final GraduationResultRepository resultRepository;
    private final StudentRepository studentRepository;
    private final TrainingProgramRepository trainingProgramRepository;
    private final StudentSummaryRepository studentSummaryRepository;
    private final EmployeeRepository employeeRepository;
    private final GraduationConditionMapper conditionMapper;
    private final GraduationResultMapper resultMapper;

    @Override
    @Transactional
    public GraduationConditionResponse createCondition(GraduationConditionRequest request) {
        TrainingProgram program = trainingProgramRepository.findById(request.getTrainingProgramId())
                .orElseThrow(() -> new EntityNotFoundException("Training Program not found"));
        
        GraduationCondition entity = conditionMapper.toEntity(request);
        entity.setTrainingProgram(program);
        
        return conditionMapper.toResponse(conditionRepository.save(entity));
    }

    @Override
    public List<GraduationConditionResponse> getAllConditions() {
        return conditionRepository.findAll().stream()
                .map(conditionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EligibilityCheckResponse checkEligibility(UUID studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        // Match condition by program and cohort
        List<GraduationCondition> conditions = conditionRepository.findByTrainingProgramIdAndAppliedCohort(
                student.getTrainingProgram().getId(), student.getCohort());
        
        if (conditions.isEmpty()) {
            throw new EntityNotFoundException("No graduation condition found for this student's program and cohort");
        }
        
        GraduationCondition condition = conditions.get(0);
        
        // Simplified logic for MVP: Fetch first summary found for student
        // In production, this would query a cumulative_gpa view or table.
        List<StudentSummary> summaries = new ArrayList<>();
        studentSummaryRepository.findByRegistrationId(student.getId()).ifPresent(summaries::add);
        
        BigDecimal currentGPA = BigDecimal.ZERO;
        Integer totalCredits = 0;
        Integer failedCredits = 0;
        
        // This is a simplified Mock of the calculation logic
        // In production, this would query a cumulative_gpa view or table.
        
        List<String> missingRequirements = new ArrayList<>();
        if (currentGPA.compareTo(condition.getMinGPA()) < 0) {
            missingRequirements.add("GPA below minimum " + condition.getMinGPA());
        }
        if (totalCredits < condition.getMinTotalCredits()) {
            missingRequirements.add("Credits below minimum " + condition.getMinTotalCredits());
        }
        
        return EligibilityCheckResponse.builder()
                .isEligible(missingRequirements.isEmpty())
                .currentGPA(currentGPA)
                .totalCredits(totalCredits)
                .failedCredits(failedCredits)
                .missingRequirements(missingRequirements)
                .build();
    }

    @Override
    @Transactional
    public GraduationResultResponse recordResult(GraduationResultRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        
        GraduationCondition condition = conditionRepository.findById(request.getConditionId())
                .orElseThrow(() -> new EntityNotFoundException("Condition not found"));
        
        Employee reviewer = employeeRepository.findById(request.getReviewerId())
                .orElseThrow(() -> new EntityNotFoundException("Reviewer not found"));

        GraduationResult entity = GraduationResult.builder()
                .student(student)
                .graduationCondition(condition)
                .gpa(request.getGpa())
                .totalCredits(request.getTotalCredits())
                .failedCredits(request.getFailedCredits())
                .result(request.getResult())
                .classification(request.getClassification())
                .decisionDate(request.getDecisionDate())
                .reviewer(reviewer)
                .note(request.getNote())
                .build();
        
        return resultMapper.toResponse(resultRepository.save(entity));
    }

    @Override
    public GraduationResultResponse getResult(UUID studentId) {
        return resultRepository.findByStudentId(studentId)
                .map(resultMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Graduation result not found for student"));
    }
}
