package com.edusys.modules.scheduling.service.impl;

import com.edusys.modules.scheduling.dto.request.SchoolYearRequest;
import com.edusys.modules.scheduling.dto.response.SchoolYearResponse;
import com.edusys.modules.scheduling.entity.SchoolYear;
import com.edusys.modules.scheduling.mapper.SchoolYearMapper;
import com.edusys.modules.scheduling.repository.SchoolYearRepository;
import com.edusys.modules.scheduling.service.SchoolYearService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SchoolYearServiceImpl implements SchoolYearService {

    private final SchoolYearRepository schoolYearRepository;
    private final SchoolYearMapper schoolYearMapper;

    @Override
    public List<SchoolYearResponse> getAll() {
        return schoolYearRepository.findAll().stream()
                .map(schoolYearMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SchoolYearResponse getById(UUID id) {
        return schoolYearRepository.findById(id)
                .map(schoolYearMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("School Year not found with id: " + id));
    }

    @Override
    @Transactional
    public SchoolYearResponse create(SchoolYearRequest request) {
        if (schoolYearRepository.findByCode(request.getCode()).isPresent()) {
            throw new RuntimeException("School Year code already exists: " + request.getCode());
        }
        SchoolYear entity = schoolYearMapper.toEntity(request);
        return schoolYearMapper.toResponse(schoolYearRepository.save(entity));
    }

    @Override
    @Transactional
    public SchoolYearResponse update(UUID id, SchoolYearRequest request) {
        SchoolYear entity = schoolYearRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("School Year not found with id: " + id));
        
        schoolYearMapper.updateEntity(request, entity);
        return schoolYearMapper.toResponse(schoolYearRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        SchoolYear entity = schoolYearRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("School Year not found with id: " + id));
        schoolYearRepository.delete(entity);
    }
}
