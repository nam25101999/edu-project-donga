package com.edusys.modules.grading.service.impl;

import com.edusys.modules.grading.dto.request.GradeScaleRequest;
import com.edusys.modules.grading.dto.response.GradeScaleResponse;
import com.edusys.modules.grading.entity.GradeScale;
import com.edusys.modules.grading.mapper.GradeScaleMapper;
import com.edusys.modules.grading.repository.GradeScaleRepository;
import com.edusys.modules.grading.service.GradeScaleService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GradeScaleServiceImpl implements GradeScaleService {

    private final GradeScaleRepository gradeScaleRepository;
    private final GradeScaleMapper gradeScaleMapper;

    @Override
    public List<GradeScaleResponse> getAll() {
        return gradeScaleRepository.findAll().stream()
                .map(gradeScaleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public GradeScaleResponse getById(UUID id) {
        return gradeScaleRepository.findById(id)
                .map(gradeScaleMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Grade Scale not found with id: " + id));
    }

    @Override
    @Transactional
    public GradeScaleResponse create(GradeScaleRequest request) {
        GradeScale entity = gradeScaleMapper.toEntity(request);
        return gradeScaleMapper.toResponse(gradeScaleRepository.save(entity));
    }

    @Override
    @Transactional
    public GradeScaleResponse update(UUID id, GradeScaleRequest request) {
        GradeScale entity = gradeScaleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Grade Scale not found with id: " + id));
        
        gradeScaleMapper.updateEntity(request, entity);
        return gradeScaleMapper.toResponse(gradeScaleRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        GradeScale entity = gradeScaleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Grade Scale not found with id: " + id));
        gradeScaleRepository.delete(entity);
    }
}
