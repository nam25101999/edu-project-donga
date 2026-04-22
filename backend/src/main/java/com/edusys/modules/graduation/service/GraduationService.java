package com.edusys.modules.graduation.service;

import com.edusys.modules.graduation.dto.*;

import java.util.List;
import java.util.UUID;

public interface GraduationService {
    GraduationConditionResponse createCondition(GraduationConditionRequest request);
    List<GraduationConditionResponse> getAllConditions();
    
    EligibilityCheckResponse checkEligibility(UUID studentId);
    
    GraduationResultResponse recordResult(GraduationResultRequest request);
    GraduationResultResponse getResult(UUID studentId);
}
