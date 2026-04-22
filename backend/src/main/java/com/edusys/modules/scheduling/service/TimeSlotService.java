package com.edusys.modules.scheduling.service;

import com.edusys.modules.scheduling.dto.request.TimeSlotRequest;
import com.edusys.modules.scheduling.dto.response.TimeSlotResponse;

import java.util.List;
import java.util.UUID;

public interface TimeSlotService {
    List<TimeSlotResponse> getAll();
    TimeSlotResponse getById(UUID id);
    TimeSlotResponse create(TimeSlotRequest request);
    TimeSlotResponse update(UUID id, TimeSlotRequest request);
    void delete(UUID id);
}
