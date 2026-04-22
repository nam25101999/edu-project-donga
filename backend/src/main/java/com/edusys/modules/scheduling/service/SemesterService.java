package com.edusys.modules.scheduling.service;

import com.edusys.modules.scheduling.dto.request.SemesterRequest;
import com.edusys.modules.scheduling.dto.response.SemesterResponse;

import java.util.List;
import java.util.UUID;

public interface SemesterService {
    List<SemesterResponse> getAll();
    SemesterResponse getById(UUID id);
    SemesterResponse create(SemesterRequest request);
    SemesterResponse update(UUID id, SemesterRequest request);
    void delete(UUID id);
}
