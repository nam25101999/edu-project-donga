package com.edusys.modules.registration.service.impl;

import com.edusys.modules.registration.dto.request.RegistrationPeriodRequest;
import com.edusys.modules.registration.dto.response.RegistrationPeriodResponse;
import com.edusys.modules.registration.entity.RegistrationPeriod;
import com.edusys.modules.registration.mapper.RegistrationPeriodMapper;
import com.edusys.modules.registration.repository.RegistrationPeriodRepository;
import com.edusys.modules.registration.service.RegistrationPeriodService;
import com.edusys.modules.scheduling.entity.Semester;
import com.edusys.modules.scheduling.repository.SemesterRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistrationPeriodServiceImpl implements RegistrationPeriodService {

    private final RegistrationPeriodRepository registrationPeriodRepository;
    private final SemesterRepository semesterRepository;
    private final RegistrationPeriodMapper registrationPeriodMapper;

    @Override
    public List<RegistrationPeriodResponse> getAll() {
        return registrationPeriodRepository.findAll().stream()
                .map(registrationPeriodMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public RegistrationPeriodResponse getById(UUID id) {
        return registrationPeriodRepository.findById(id)
                .map(registrationPeriodMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Registration Period not found with id: " + id));
    }

    @Override
    @Transactional
    public RegistrationPeriodResponse create(RegistrationPeriodRequest request) {
        RegistrationPeriod entity = registrationPeriodMapper.toEntity(request);

        if (request.getSemesterId() != null) {
            Semester semester = semesterRepository.findById(request.getSemesterId())
                    .orElseThrow(() -> new EntityNotFoundException("Semester not found"));
            entity.setSemester(semester);
        }

        return registrationPeriodMapper.toResponse(registrationPeriodRepository.save(entity));
    }

    @Override
    @Transactional
    public RegistrationPeriodResponse update(UUID id, RegistrationPeriodRequest request) {
        RegistrationPeriod entity = registrationPeriodRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Registration Period not found with id: " + id));
        
        registrationPeriodMapper.updateEntity(request, entity);

        if (request.getSemesterId() != null) {
            Semester semester = semesterRepository.findById(request.getSemesterId())
                    .orElseThrow(() -> new EntityNotFoundException("Semester not found"));
            entity.setSemester(semester);
        }

        return registrationPeriodMapper.toResponse(registrationPeriodRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        RegistrationPeriod entity = registrationPeriodRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Registration Period not found with id: " + id));
        registrationPeriodRepository.delete(entity);
    }
}
