package com.edusys.modules.exams.service.impl;

import com.edusys.modules.exams.dto.request.ExamResultRequest;
import com.edusys.modules.exams.dto.response.ExamResultResponse;
import com.edusys.modules.exams.entity.ExamRegistration;
import com.edusys.modules.exams.entity.ExamResult;
import com.edusys.modules.exams.mapper.ExamResultMapper;
import com.edusys.modules.exams.repository.ExamRegistrationRepository;
import com.edusys.modules.exams.repository.ExamResultRepository;
import com.edusys.modules.exams.service.ExamGradingService;
import com.edusys.modules.staff.entity.Employee;
import com.edusys.modules.staff.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExamGradingServiceImpl implements ExamGradingService {

    private final ExamResultRepository examResultRepository;
    private final ExamRegistrationRepository registrationRepository;
    private final EmployeeRepository employeeRepository;
    private final ExamResultMapper examResultMapper;

    @Override
    @Transactional
    public ExamResultResponse inputScore(ExamResultRequest request) {
        ExamRegistration registration = registrationRepository.findById(request.getRegistrationId())
                .orElseThrow(() -> new EntityNotFoundException("Registration not found"));

        Employee grader = employeeRepository.findById(request.getGraderId())
                .orElseThrow(() -> new EntityNotFoundException("Grader not found"));

        ExamResult result = examResultRepository.findByRegistrationId(request.getRegistrationId())
                .orElse(new ExamResult());

        if (result.getIsLocked() != null && result.getIsLocked()) {
            throw new IllegalStateException("Result is locked and cannot be modified");
        }

        result.setRegistration(registration);
        result.setScore(request.getScore());
        result.setGrader(grader);
        result.setGradedAt(LocalDateTime.now());
        result.setStatus(request.getStatus());

        return examResultMapper.toResponse(examResultRepository.save(result));
    }

    @Override
    @Transactional
    public void lockResult(UUID resultId) {
        ExamResult result = examResultRepository.findById(resultId)
                .orElseThrow(() -> new EntityNotFoundException("Result not found"));
        result.setIsLocked(true);
        examResultRepository.save(result);
    }
}
