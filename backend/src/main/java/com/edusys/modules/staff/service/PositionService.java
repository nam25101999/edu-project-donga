package com.edusys.modules.staff.service;

import com.edusys.modules.staff.dto.request.PositionRequest;
import com.edusys.modules.staff.dto.response.PositionResponse;

import java.util.List;
import java.util.UUID;

public interface PositionService {
    List<PositionResponse> getAll();
    PositionResponse getById(UUID id);
    PositionResponse create(PositionRequest request);
    PositionResponse update(UUID id, PositionRequest request);
    void delete(UUID id);
}
