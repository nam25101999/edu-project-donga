package com.edusys.modules.infrastructure.service;

import com.edusys.modules.infrastructure.dto.request.RoomRequest;
import com.edusys.modules.infrastructure.dto.response.RoomResponse;

import java.util.List;
import java.util.UUID;

public interface RoomService {
    List<RoomResponse> getAll();
    List<RoomResponse> getByBuilding(UUID buildingId);
    List<RoomResponse> getByFloor(UUID floorId);
    RoomResponse getById(UUID id);
    RoomResponse create(RoomRequest request);
    RoomResponse update(UUID id, RoomRequest request);
    void delete(UUID id);
}
