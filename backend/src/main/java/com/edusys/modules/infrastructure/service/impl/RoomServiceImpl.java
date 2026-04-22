package com.edusys.modules.infrastructure.service.impl;

import com.edusys.modules.infrastructure.dto.request.RoomRequest;
import com.edusys.modules.infrastructure.dto.response.RoomResponse;
import com.edusys.modules.infrastructure.entity.Building;
import com.edusys.modules.infrastructure.entity.Floor;
import com.edusys.modules.infrastructure.entity.Room;
import com.edusys.modules.infrastructure.mapper.RoomMapper;
import com.edusys.modules.infrastructure.repository.BuildingRepository;
import com.edusys.modules.infrastructure.repository.FloorRepository;
import com.edusys.modules.infrastructure.repository.RoomRepository;
import com.edusys.modules.infrastructure.service.RoomService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final BuildingRepository buildingRepository;
    private final FloorRepository floorRepository;
    private final RoomMapper roomMapper;

    @Override
    public List<RoomResponse> getAll() {
        return roomRepository.findAll().stream()
                .map(roomMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<RoomResponse> getByBuilding(UUID buildingId) {
        return roomRepository.findByBuildingId(buildingId).stream()
                .map(roomMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<RoomResponse> getByFloor(UUID floorId) {
        return roomRepository.findByFloorId(floorId).stream()
                .map(roomMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public RoomResponse getById(UUID id) {
        return roomRepository.findById(id)
                .map(roomMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Room not found with id: " + id));
    }

    @Override
    @Transactional
    public RoomResponse create(RoomRequest request) {
        if (roomRepository.findByCode(request.getCode()).isPresent()) {
            throw new RuntimeException("Room code already exists: " + request.getCode());
        }

        Room entity = roomMapper.toEntity(request);

        if (request.getBuildingId() != null) {
            Building building = buildingRepository.findById(request.getBuildingId())
                    .orElseThrow(() -> new EntityNotFoundException("Building not found"));
            entity.setBuilding(building);
        }

        if (request.getFloorId() != null) {
            Floor floor = floorRepository.findById(request.getFloorId())
                    .orElseThrow(() -> new EntityNotFoundException("Floor not found"));
            entity.setFloor(floor);
        }

        return roomMapper.toResponse(roomRepository.save(entity));
    }

    @Override
    @Transactional
    public RoomResponse update(UUID id, RoomRequest request) {
        Room entity = roomRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Room not found with id: " + id));
        
        roomMapper.updateEntity(request, entity);

        if (request.getBuildingId() != null) {
            Building building = buildingRepository.findById(request.getBuildingId())
                    .orElseThrow(() -> new EntityNotFoundException("Building not found"));
            entity.setBuilding(building);
        }

        if (request.getFloorId() != null) {
            Floor floor = floorRepository.findById(request.getFloorId())
                    .orElseThrow(() -> new EntityNotFoundException("Floor not found"));
            entity.setFloor(floor);
        }

        return roomMapper.toResponse(roomRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Room entity = roomRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Room not found with id: " + id));
        roomRepository.delete(entity);
    }
}
