package com.edusys.modules.grading.service.impl;

import com.edusys.modules.grading.dto.request.StudentComponentGradeRequest;
import com.edusys.modules.grading.dto.response.StudentComponentGradeResponse;
import com.edusys.modules.grading.dto.response.StudentSummaryResponse;
import com.edusys.modules.grading.entity.GradeComponent;
import com.edusys.modules.grading.entity.GradeScale;
import com.edusys.modules.grading.entity.StudentComponentGrade;
import com.edusys.modules.grading.entity.StudentSummary;
import com.edusys.modules.grading.mapper.StudentComponentGradeMapper;
import com.edusys.modules.grading.mapper.StudentSummaryMapper;
import com.edusys.modules.grading.repository.GradeComponentRepository;
import com.edusys.modules.grading.repository.GradeScaleRepository;
import com.edusys.modules.grading.repository.StudentComponentGradeRepository;
import com.edusys.modules.grading.repository.StudentSummaryRepository;
import com.edusys.modules.grading.service.StudentGradeService;
import com.edusys.modules.registration.entity.CourseRegistration;
import com.edusys.modules.registration.repository.CourseRegistrationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentGradeServiceImpl implements StudentGradeService {

    private final StudentComponentGradeRepository componentGradeRepository;
    private final StudentSummaryRepository summaryRepository;
    private final GradeComponentRepository componentRepository;
    private final GradeScaleRepository scaleRepository;
    private final CourseRegistrationRepository registrationRepository;
    private final StudentComponentGradeMapper componentGradeMapper;
    private final StudentSummaryMapper summaryMapper;

    @Override
    public List<StudentComponentGradeResponse> getScoresByRegistration(UUID registrationId) {
        return componentGradeRepository.findByRegistrationId(registrationId).stream()
                .map(componentGradeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StudentComponentGradeResponse inputScore(StudentComponentGradeRequest request) {
        CourseRegistration reg = registrationRepository.findById(request.getRegistrationId())
                .orElseThrow(() -> new EntityNotFoundException("Registration not found"));
        
        GradeComponent component = componentRepository.findById(request.getGradeComponentId())
                .orElseThrow(() -> new EntityNotFoundException("Grade Component not found"));

        StudentComponentGrade entity = componentGradeMapper.toEntity(request);
        entity.setRegistration(reg);
        entity.setGradeComponent(component);

        return componentGradeMapper.toResponse(componentGradeRepository.save(entity));
    }

    @Override
    @Transactional
    public StudentSummaryResponse calculateFinalGrade(UUID registrationId) {
        CourseRegistration reg = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new EntityNotFoundException("Registration not found"));

        List<StudentComponentGrade> scores = componentGradeRepository.findByRegistrationId(registrationId);
        
        // Calculate weighted average
        BigDecimal totalScore = BigDecimal.ZERO;
        for (StudentComponentGrade score : scores) {
            BigDecimal weight = score.getGradeComponent().getWeightPercentage();
            BigDecimal points = score.getScore().multiply(weight);
            totalScore = totalScore.add(points);
        }
        totalScore = totalScore.setScale(2, RoundingMode.HALF_UP);

        // Map to Grade Scale
        List<GradeScale> scales = scaleRepository.findAll();
        BigDecimal finalScore = totalScore;
        GradeScale scale = scales.stream()
                .filter(s -> finalScore.compareTo(s.getMinScore()) >= 0 && finalScore.compareTo(s.getMaxScore()) <= 0)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No grade scale found for score: " + finalScore));

        // Create or Update Summary
        StudentSummary summary = summaryRepository.findByRegistrationId(registrationId)
                .orElse(new StudentSummary());
        
        summary.setRegistration(reg);
        summary.setTotalScore(totalScore);
        summary.setGradeScale(scale);
        summary.setLetterGrade(scale.getLetterGrade());
        summary.setGpaValue(scale.getGpaValue());
        summary.setResult(scale.getIsPass() ? "PASS" : "FAIL");
        summary.setIsFinalized(true);

        return summaryMapper.toResponse(summaryRepository.save(summary));
    }

    @Override
    public StudentSummaryResponse getSummary(UUID registrationId) {
        return summaryRepository.findByRegistrationId(registrationId)
                .map(summaryMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("No grade summary found for registration: " + registrationId));
    }
}
