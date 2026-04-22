package com.edusys.modules.infrastructure.service;

import com.edusys.modules.infrastructure.dto.request.FloorRequest;
import com.edusys.modules.infrastructure.dto.response.FloorResponse;

import java.util.List;
import java.util.UUID;

public interface FloorService {
    List<FloorResponse> getAll();
    List<FloorResponse> getByBuilding(UUID buildingId);
    FloorResponse getById(UUID id);
    FloorResponse create(FloorRequest request);
    FloorResponse update(UUID id, FloorRequest request);
    void delete(UUID id);
}
