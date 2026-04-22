package com.edusys.modules.grading.service;

import com.edusys.modules.grading.dto.request.StudentComponentGradeRequest;
import com.edusys.modules.grading.dto.response.StudentComponentGradeResponse;
import com.edusys.modules.grading.dto.response.StudentSummaryResponse;

import java.util.List;
import java.util.UUID;

public interface StudentGradeService {
    List<StudentComponentGradeResponse> getScoresByRegistration(UUID registrationId);
    StudentComponentGradeResponse inputScore(StudentComponentGradeRequest request);
    StudentSummaryResponse calculateFinalGrade(UUID registrationId);
    StudentSummaryResponse getSummary(UUID registrationId);
}
