package com.edusys.modules.grading.service;

import com.edusys.modules.grading.dto.request.GradeScaleRequest;
import com.edusys.modules.grading.dto.response.GradeScaleResponse;

import java.util.List;
import java.util.UUID;

public interface GradeScaleService {
    List<GradeScaleResponse> getAll();
    GradeScaleResponse getById(UUID id);
    GradeScaleResponse create(GradeScaleRequest request);
    GradeScaleResponse update(UUID id, GradeScaleRequest request);
    void delete(UUID id);
}
