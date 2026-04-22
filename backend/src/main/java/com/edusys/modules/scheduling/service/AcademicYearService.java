package com.edusys.modules.scheduling.service;

import com.edusys.modules.scheduling.dto.request.AcademicYearRequest;
import com.edusys.modules.scheduling.dto.response.AcademicYearResponse;

import java.util.List;
import java.util.UUID;

public interface AcademicYearService {
    List<AcademicYearResponse> getAll();
    AcademicYearResponse getById(UUID id);
    AcademicYearResponse create(AcademicYearRequest request);
    AcademicYearResponse update(UUID id, AcademicYearRequest request);
    void delete(UUID id);
}
