package com.edusys.modules.scheduling.service;

import com.edusys.modules.scheduling.dto.request.SchoolYearRequest;
import com.edusys.modules.scheduling.dto.response.SchoolYearResponse;

import java.util.List;
import java.util.UUID;

public interface SchoolYearService {
    List<SchoolYearResponse> getAll();
    SchoolYearResponse getById(UUID id);
    SchoolYearResponse create(SchoolYearRequest request);
    SchoolYearResponse update(UUID id, SchoolYearRequest request);
    void delete(UUID id);
}
