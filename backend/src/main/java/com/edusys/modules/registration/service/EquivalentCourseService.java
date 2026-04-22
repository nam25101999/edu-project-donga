package com.edusys.modules.registration.service;

import com.edusys.modules.registration.dto.request.EquivalentCourseRequest;
import com.edusys.modules.registration.dto.response.EquivalentCourseResponse;

import java.util.List;
import java.util.UUID;

public interface EquivalentCourseService {
    List<EquivalentCourseResponse> getAll();
    EquivalentCourseResponse create(EquivalentCourseRequest request);
    void delete(UUID id);
}
