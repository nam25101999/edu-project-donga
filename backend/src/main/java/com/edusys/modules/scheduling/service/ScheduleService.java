package com.edusys.modules.scheduling.service;

import com.edusys.modules.scheduling.dto.request.ScheduleRequest;
import com.edusys.modules.scheduling.dto.response.ScheduleResponse;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ScheduleService {
    List<ScheduleResponse> getByCourseSection(UUID courseSectionId);
    List<ScheduleResponse> getByLecturer(UUID lecturerId);
    List<ScheduleResponse> getByRoom(UUID roomId);
    List<ScheduleResponse> getByDate(LocalDate date);
    ScheduleResponse create(ScheduleRequest request);
    ScheduleResponse update(UUID id, ScheduleRequest request);
    void delete(UUID id);
}
