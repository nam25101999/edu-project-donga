package com.edusys.modules.scheduling.service.impl;

import com.edusys.modules.scheduling.dto.request.TimeSlotRequest;
import com.edusys.modules.scheduling.dto.response.TimeSlotResponse;
import com.edusys.modules.scheduling.entity.TimeSlot;
import com.edusys.modules.scheduling.mapper.TimeSlotMapper;
import com.edusys.modules.scheduling.repository.TimeSlotRepository;
import com.edusys.modules.scheduling.service.TimeSlotService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TimeSlotServiceImpl implements TimeSlotService {

    private final TimeSlotRepository timeSlotRepository;
    private final TimeSlotMapper timeSlotMapper;

    @Override
    public List<TimeSlotResponse> getAll() {
        return timeSlotRepository.findAll().stream()
                .map(timeSlotMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TimeSlotResponse getById(UUID id) {
        return timeSlotRepository.findById(id)
                .map(timeSlotMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Time Slot not found with id: " + id));
    }

    @Override
    @Transactional
    public TimeSlotResponse create(TimeSlotRequest request) {
        if (timeSlotRepository.findBySlotCode(request.getSlotCode()).isPresent()) {
            throw new RuntimeException("Time Slot code already exists: " + request.getSlotCode());
        }
        TimeSlot entity = timeSlotMapper.toEntity(request);
        return timeSlotMapper.toResponse(timeSlotRepository.save(entity));
    }

    @Override
    @Transactional
    public TimeSlotResponse update(UUID id, TimeSlotRequest request) {
        TimeSlot entity = timeSlotRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Time Slot not found with id: " + id));
        
        timeSlotMapper.updateEntity(request, entity);
        return timeSlotMapper.toResponse(timeSlotRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        TimeSlot entity = timeSlotRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Time Slot not found with id: " + id));
        timeSlotRepository.delete(entity);
    }
}
