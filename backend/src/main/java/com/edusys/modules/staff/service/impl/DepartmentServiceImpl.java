package com.edusys.modules.staff.service.impl;

import com.edusys.modules.staff.dto.request.DepartmentRequest;
import com.edusys.modules.staff.dto.response.DepartmentResponse;
import com.edusys.modules.staff.entity.Department;
import com.edusys.modules.staff.mapper.DepartmentMapper;
import com.edusys.modules.staff.repository.DepartmentRepository;
import com.edusys.modules.staff.service.DepartmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAll() {
        return departmentRepository.findAll().stream()
                .map(departmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getById(UUID id) {
        return departmentRepository.findById(id)
                .map(departmentMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
    }

    @Override
    @Transactional
    public DepartmentResponse create(DepartmentRequest request) {
        if (departmentRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Department code already exists: " + request.getCode());
        }
        Department entity = departmentMapper.toEntity(request);
        return departmentMapper.toResponse(departmentRepository.save(entity));
    }

    @Override
    @Transactional
    public DepartmentResponse update(UUID id, DepartmentRequest request) {
        Department entity = departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
        
        departmentMapper.updateEntity(request, entity);
        return departmentMapper.toResponse(departmentRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Department entity = departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
        departmentRepository.delete(entity);
    }
}
