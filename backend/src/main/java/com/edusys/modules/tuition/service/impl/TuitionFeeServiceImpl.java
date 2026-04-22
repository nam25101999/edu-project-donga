package com.edusys.modules.tuition.service.impl;

import com.edusys.modules.academic.entity.Major;
import com.edusys.modules.academic.repository.MajorRepository;
import com.edusys.modules.tuition.dto.request.TuitionFeeRequest;
import com.edusys.modules.tuition.dto.response.TuitionFeeResponse;
import com.edusys.modules.tuition.entity.TuitionFee;
import com.edusys.modules.tuition.mapper.TuitionFeeMapper;
import com.edusys.modules.tuition.repository.TuitionFeeRepository;
import com.edusys.modules.tuition.service.TuitionFeeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TuitionFeeServiceImpl implements TuitionFeeService {

    private final TuitionFeeRepository tuitionFeeRepository;
    private final MajorRepository majorRepository;
    private final TuitionFeeMapper tuitionFeeMapper;

    @Override
    public List<TuitionFeeResponse> getAll() {
        return tuitionFeeRepository.findAll().stream()
                .map(tuitionFeeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TuitionFeeResponse getById(UUID id) {
        return tuitionFeeRepository.findById(id)
                .map(tuitionFeeMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Tuition Fee not found with id: " + id));
    }

    @Override
    @Transactional
    public TuitionFeeResponse create(TuitionFeeRequest request) {
        TuitionFee entity = tuitionFeeMapper.toEntity(request);
        
        if (request.getProgramId() != null) {
            Major major = majorRepository.findById(request.getProgramId())
                    .orElseThrow(() -> new EntityNotFoundException("Major not found"));
            entity.setProgram(major);
        }

        return tuitionFeeMapper.toResponse(tuitionFeeRepository.save(entity));
    }

    @Override
    @Transactional
    public TuitionFeeResponse update(UUID id, TuitionFeeRequest request) {
        TuitionFee entity = tuitionFeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tuition Fee not found with id: " + id));
        
        tuitionFeeMapper.updateEntity(request, entity);

        if (request.getProgramId() != null) {
            Major major = majorRepository.findById(request.getProgramId())
                    .orElseThrow(() -> new EntityNotFoundException("Major not found"));
            entity.setProgram(major);
        }

        return tuitionFeeMapper.toResponse(tuitionFeeRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        TuitionFee entity = tuitionFeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tuition Fee not found with id: " + id));
        tuitionFeeRepository.delete(entity);
    }
}
