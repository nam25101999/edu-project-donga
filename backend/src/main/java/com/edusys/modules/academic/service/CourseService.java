package com.edusys.modules.academic.service;

import com.edusys.modules.academic.dto.request.CourseRequest;
import com.edusys.modules.academic.dto.response.CourseResponse;

import java.util.List;
import java.util.UUID;

public interface CourseService {
    List<CourseResponse> getAll();
    CourseResponse getById(UUID id);
    CourseResponse getByCode(String code);
    CourseResponse create(CourseRequest request);
    CourseResponse update(UUID id, CourseRequest request);
    void delete(UUID id);
}
