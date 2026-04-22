package com.edusys.modules.infrastructure.service.impl;

import com.edusys.modules.infrastructure.dto.request.BuildingRequest;
import com.edusys.modules.infrastructure.dto.response.BuildingResponse;
import com.edusys.modules.infrastructure.entity.Building;
import com.edusys.modules.infrastructure.mapper.BuildingMapper;
import com.edusys.modules.infrastructure.repository.BuildingRepository;
import com.edusys.modules.infrastructure.service.BuildingService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BuildingServiceImpl implements BuildingService {

    private final BuildingRepository buildingRepository;
    private final BuildingMapper buildingMapper;

    @Override
    public List<BuildingResponse> getAll() {
        return buildingRepository.findAll().stream()
                .map(buildingMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public BuildingResponse getById(UUID id) {
        return buildingRepository.findById(id)
                .map(buildingMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Building not found with id: " + id));
    }

    @Override
    @Transactional
    public BuildingResponse create(BuildingRequest request) {
        if (buildingRepository.findByCode(request.getCode()).isPresent()) {
            throw new RuntimeException("Building code already exists: " + request.getCode());
        }
        Building entity = buildingMapper.toEntity(request);
        return buildingMapper.toResponse(buildingRepository.save(entity));
    }

    @Override
    @Transactional
    public BuildingResponse update(UUID id, BuildingRequest request) {
        Building entity = buildingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Building not found with id: " + id));
        
        buildingMapper.updateEntity(request, entity);
        return buildingMapper.toResponse(buildingRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Building entity = buildingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Building not found with id: " + id));
        buildingRepository.delete(entity);
    }
}
