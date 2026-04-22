package com.edusys.modules.infrastructure.service;

import com.edusys.modules.infrastructure.dto.request.BuildingRequest;
import com.edusys.modules.infrastructure.dto.response.BuildingResponse;

import java.util.List;
import java.util.UUID;

public interface BuildingService {
    List<BuildingResponse> getAll();
    BuildingResponse getById(UUID id);
    BuildingResponse create(BuildingRequest request);
    BuildingResponse update(UUID id, BuildingRequest request);
    void delete(UUID id);
}
