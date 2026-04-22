package com.edusys.modules.grading.service;

import com.edusys.modules.grading.dto.request.GradeComponentRequest;
import com.edusys.modules.grading.dto.response.GradeComponentResponse;

import java.util.List;
import java.util.UUID;

public interface GradeComponentService {
    List<GradeComponentResponse> getBySection(UUID sectionId);
    GradeComponentResponse create(GradeComponentRequest request);
    GradeComponentResponse update(UUID id, GradeComponentRequest request);
    void delete(UUID id);
}
