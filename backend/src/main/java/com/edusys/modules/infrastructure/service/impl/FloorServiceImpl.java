package com.edusys.modules.infrastructure.service.impl;

import com.edusys.modules.infrastructure.dto.request.FloorRequest;
import com.edusys.modules.infrastructure.dto.response.FloorResponse;
import com.edusys.modules.infrastructure.entity.Building;
import com.edusys.modules.infrastructure.entity.Floor;
import com.edusys.modules.infrastructure.mapper.FloorMapper;
import com.edusys.modules.infrastructure.repository.BuildingRepository;
import com.edusys.modules.infrastructure.repository.FloorRepository;
import com.edusys.modules.infrastructure.service.FloorService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FloorServiceImpl implements FloorService {

    private final FloorRepository floorRepository;
    private final BuildingRepository buildingRepository;
    private final FloorMapper floorMapper;

    @Override
    @Transactional(readOnly = true)
    public List<FloorResponse> getAll() {
        return floorRepository.findAll().stream()
                .map(floorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<FloorResponse> getByBuilding(UUID buildingId) {
        return floorRepository.findByBuildingId(buildingId).stream()
                .map(floorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public FloorResponse getById(UUID id) {
        return floorRepository.findById(id)
                .map(floorMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Floor not found with id: " + id));
    }

    @Override
    @Transactional
    public FloorResponse create(FloorRequest request) {
        // Auto-generate code if not provided
        if (request.getCode() == null || request.getCode().isBlank()) {
            String prefix = request.getBuildingId() != null ? "F" : "FL";
            request.setCode(prefix + (request.getFloorNumber() != null ? request.getFloorNumber() : System.currentTimeMillis()));
        }

        // Make code unique if it already exists
        String baseCode = request.getCode();
        String finalCode = baseCode;
        int counter = 1;
        while (floorRepository.findByCode(finalCode).isPresent()) {
            finalCode = baseCode + "_" + counter++;
        }
        request.setCode(finalCode);

        Floor entity = floorMapper.toEntity(request);

        if (request.getBuildingId() != null) {
            Building building = buildingRepository.findById(request.getBuildingId())
                    .orElseThrow(() -> new EntityNotFoundException("Building not found"));
            entity.setBuilding(building);
        }

        return floorMapper.toResponse(floorRepository.save(entity));
    }

    @Override
    @Transactional
    public FloorResponse update(UUID id, FloorRequest request) {
        Floor entity = floorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Floor not found with id: " + id));
        
        floorMapper.updateEntity(request, entity);

        if (request.getBuildingId() != null) {
            Building building = buildingRepository.findById(request.getBuildingId())
                    .orElseThrow(() -> new EntityNotFoundException("Building not found"));
            entity.setBuilding(building);
        }

        return floorMapper.toResponse(floorRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Floor entity = floorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Floor not found with id: " + id));
        floorRepository.delete(entity);
    }
}
