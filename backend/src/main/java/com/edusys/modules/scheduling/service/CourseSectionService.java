package com.edusys.modules.scheduling.service;

import com.edusys.modules.scheduling.dto.request.CourseSectionRequest;
import com.edusys.modules.scheduling.dto.response.CourseSectionResponse;

import java.util.List;
import java.util.UUID;

public interface CourseSectionService {
    List<CourseSectionResponse> getAll();
    List<CourseSectionResponse> getByDepartmentId(UUID departmentId);
    CourseSectionResponse getById(UUID id);
    CourseSectionResponse create(CourseSectionRequest request);
    CourseSectionResponse update(UUID id, CourseSectionRequest request);
    void delete(UUID id);
}
