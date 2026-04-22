package com.edusys.modules.scheduling.service.impl;

import com.edusys.modules.scheduling.dto.request.AcademicYearRequest;
import com.edusys.modules.scheduling.dto.response.AcademicYearResponse;
import com.edusys.modules.scheduling.entity.AcademicYear;
import com.edusys.modules.scheduling.mapper.AcademicYearMapper;
import com.edusys.modules.scheduling.repository.AcademicYearRepository;
import com.edusys.modules.scheduling.service.AcademicYearService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AcademicYearServiceImpl implements AcademicYearService {

    private final AcademicYearRepository academicYearRepository;
    private final AcademicYearMapper academicYearMapper;

    @Override
    public List<AcademicYearResponse> getAll() {
        return academicYearRepository.findAll().stream()
                .map(academicYearMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AcademicYearResponse getById(UUID id) {
        return academicYearRepository.findById(id)
                .map(academicYearMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Academic Year not found with id: " + id));
    }

    @Override
    @Transactional
    public AcademicYearResponse create(AcademicYearRequest request) {
        if (academicYearRepository.findByCode(request.getCode()).isPresent()) {
            throw new RuntimeException("Academic Year code already exists: " + request.getCode());
        }
        AcademicYear entity = academicYearMapper.toEntity(request);
        return academicYearMapper.toResponse(academicYearRepository.save(entity));
    }

    @Override
    @Transactional
    public AcademicYearResponse update(UUID id, AcademicYearRequest request) {
        AcademicYear entity = academicYearRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Academic Year not found with id: " + id));
        
        academicYearMapper.updateEntity(request, entity);
        return academicYearMapper.toResponse(academicYearRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        AcademicYear entity = academicYearRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Academic Year not found with id: " + id));
        academicYearRepository.delete(entity);
    }
}
