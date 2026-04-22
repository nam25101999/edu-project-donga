package com.edusys.modules.scheduling.service.impl;

import com.edusys.modules.scheduling.dto.request.SemesterRequest;
import com.edusys.modules.scheduling.dto.response.SemesterResponse;
import com.edusys.modules.scheduling.entity.SchoolYear;
import com.edusys.modules.scheduling.entity.Semester;
import com.edusys.modules.scheduling.mapper.SemesterMapper;
import com.edusys.modules.scheduling.repository.SchoolYearRepository;
import com.edusys.modules.scheduling.repository.SemesterRepository;
import com.edusys.modules.scheduling.service.SemesterService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SemesterServiceImpl implements SemesterService {

    private final SemesterRepository semesterRepository;
    private final SchoolYearRepository schoolYearRepository;
    private final SemesterMapper semesterMapper;

    @Override
    public List<SemesterResponse> getAll() {
        return semesterRepository.findAll().stream()
                .map(semesterMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SemesterResponse getById(UUID id) {
        return semesterRepository.findById(id)
                .map(semesterMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Semester not found with id: " + id));
    }

    @Override
    @Transactional
    public SemesterResponse create(SemesterRequest request) {
        if (semesterRepository.findByCode(request.getCode()).isPresent()) {
            throw new RuntimeException("Semester code already exists: " + request.getCode());
        }

        Semester entity = semesterMapper.toEntity(request);

        if (request.getSchoolYearId() != null) {
            SchoolYear schoolYear = schoolYearRepository.findById(request.getSchoolYearId())
                    .orElseThrow(() -> new EntityNotFoundException("School Year not found"));
            entity.setSchoolYear(schoolYear);
            entity.setSchoolYearName(schoolYear.getName());
        }

        return semesterMapper.toResponse(semesterRepository.save(entity));
    }

    @Override
    @Transactional
    public SemesterResponse update(UUID id, SemesterRequest request) {
        Semester entity = semesterRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Semester not found with id: " + id));
        
        semesterMapper.updateEntity(request, entity);

        if (request.getSchoolYearId() != null) {
            SchoolYear schoolYear = schoolYearRepository.findById(request.getSchoolYearId())
                    .orElseThrow(() -> new EntityNotFoundException("School Year not found"));
            entity.setSchoolYear(schoolYear);
            entity.setSchoolYearName(schoolYear.getName());
        }

        return semesterMapper.toResponse(semesterRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Semester entity = semesterRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Semester not found with id: " + id));
        semesterRepository.delete(entity);
    }
}
