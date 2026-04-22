package com.edusys.modules.staff.service.impl;

import com.edusys.modules.staff.dto.request.PositionRequest;
import com.edusys.modules.staff.dto.response.PositionResponse;
import com.edusys.modules.staff.entity.Position;
import com.edusys.modules.staff.mapper.PositionMapper;
import com.edusys.modules.staff.repository.PositionRepository;
import com.edusys.modules.staff.service.PositionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {

    private final PositionRepository positionRepository;
    private final PositionMapper positionMapper;

    @Override
    public List<PositionResponse> getAll() {
        return positionRepository.findAll().stream()
                .map(positionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PositionResponse getById(UUID id) {
        return positionRepository.findById(id)
                .map(positionMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Position not found with id: " + id));
    }

    @Override
    @Transactional
    public PositionResponse create(PositionRequest request) {
        if (positionRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Position code already exists: " + request.getCode());
        }
        Position entity = positionMapper.toEntity(request);
        return positionMapper.toResponse(positionRepository.save(entity));
    }

    @Override
    @Transactional
    public PositionResponse update(UUID id, PositionRequest request) {
        Position entity = positionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Position not found with id: " + id));
        
        positionMapper.updateEntity(request, entity);
        return positionMapper.toResponse(positionRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Position entity = positionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Position not found with id: " + id));
        positionRepository.delete(entity);
    }
}
