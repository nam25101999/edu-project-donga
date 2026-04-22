package com.edusys.modules.exams.service;

import com.edusys.modules.exams.dto.request.ExamResultRequest;
import com.edusys.modules.exams.dto.response.ExamResultResponse;

import java.util.UUID;

public interface ExamGradingService {
    ExamResultResponse inputScore(ExamResultRequest request);
    void lockResult(UUID resultId);
}
