package com.edusys.modules.academic.service.impl;

import com.edusys.modules.academic.dto.request.MajorRequest;
import com.edusys.modules.academic.dto.response.MajorResponse;
import com.edusys.modules.academic.entity.Major;
import com.edusys.modules.academic.mapper.MajorMapper;
import com.edusys.modules.academic.repository.MajorRepository;
import com.edusys.modules.academic.service.MajorService;
import com.edusys.modules.staff.entity.Department;
import com.edusys.modules.staff.repository.DepartmentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MajorServiceImpl implements MajorService {

    private final MajorRepository majorRepository;
    private final DepartmentRepository departmentRepository;
    private final MajorMapper majorMapper;

    @Override
    public List<MajorResponse> getAll() {
        return majorRepository.findAll().stream()
                .map(majorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<MajorResponse> getByDepartmentId(UUID departmentId) {
        return majorRepository.findByDepartmentId(departmentId).stream()
                .map(majorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MajorResponse getById(UUID id) {
        return majorRepository.findById(id)
                .map(majorMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Major not found with id: " + id));
    }

    @Override
    public MajorResponse getByCode(String code) {
        return majorRepository.findByCode(code)
                .map(majorMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Major not found with code: " + code));
    }

    @Override
    @Transactional
    public MajorResponse create(MajorRequest request) {
        if (majorRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Major code already exists: " + request.getCode());
        }

        Major major = majorMapper.toEntity(request);
        
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new EntityNotFoundException("Department not found: " + request.getDepartmentId()));
            major.setDepartment(department);
        }

        return majorMapper.toResponse(majorRepository.save(major));
    }

    @Override
    @Transactional
    public MajorResponse update(UUID id, MajorRequest request) {
        Major major = majorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Major not found with id: " + id));

        majorMapper.updateEntity(request, major);

        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new EntityNotFoundException("Department not found"));
            major.setDepartment(department);
        }

        return majorMapper.toResponse(majorRepository.save(major));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Major major = majorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Major not found with id: " + id));
        majorRepository.delete(major);
    }
}
