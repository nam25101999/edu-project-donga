package com.edusys.modules.students.service.impl;

import com.edusys.modules.students.dto.request.StudentClassRequest;
import com.edusys.modules.students.dto.response.StudentClassResponse;
import com.edusys.modules.students.entity.StudentClass;
import com.edusys.modules.students.mapper.StudentClassMapper;
import com.edusys.modules.students.repository.StudentClassRepository;
import com.edusys.modules.staff.repository.EmployeeRepository;
import com.edusys.modules.students.service.StudentClassService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentClassServiceImpl implements StudentClassService {

    private final StudentClassRepository studentClassRepository;
    private final EmployeeRepository employeeRepository;
    private final StudentClassMapper studentClassMapper;

    @Override
    public List<StudentClassResponse> getAll() {
        return studentClassRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentClassResponse> getByDepartmentId(UUID departmentId) {
        return studentClassRepository.findByDepartmentId(departmentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentClassResponse> getByMajorId(UUID majorId) {
        return studentClassRepository.findByMajorId(majorId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentClassResponse getById(UUID id) {
        return studentClassRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new EntityNotFoundException("Student Class not found with id: " + id));
    }

    private StudentClassResponse mapToResponse(StudentClass entity) {
        StudentClassResponse response = studentClassMapper.toResponse(entity);
        if (entity.getAdvisor() != null) {
            employeeRepository.findById(entity.getAdvisor().getId())
                    .ifPresent(emp -> response.setAdvisorName(emp.getFullName()));
        }
        return response;
    }

    @Override
    @Transactional
    public StudentClassResponse create(StudentClassRequest request) {
        if (studentClassRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Class code already exists: " + request.getCode());
        }
        StudentClass entity = studentClassMapper.toEntity(request);
        return studentClassMapper.toResponse(studentClassRepository.save(entity));
    }

    @Override
    @Transactional
    public StudentClassResponse update(UUID id, StudentClassRequest request) {
        StudentClass entity = studentClassRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student Class not found with id: " + id));

        studentClassMapper.updateEntity(request, entity);
        return studentClassMapper.toResponse(studentClassRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        StudentClass entity = studentClassRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student Class not found with id: " + id));
        studentClassRepository.delete(entity);
    }
}
