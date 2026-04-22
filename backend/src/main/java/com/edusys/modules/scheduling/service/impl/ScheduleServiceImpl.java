package com.edusys.modules.scheduling.service.impl;

import com.edusys.modules.infrastructure.entity.Room;
import com.edusys.modules.infrastructure.repository.RoomRepository;
import com.edusys.modules.scheduling.dto.request.ScheduleRequest;
import com.edusys.modules.scheduling.dto.response.ScheduleResponse;
import com.edusys.modules.scheduling.entity.CourseSection;
import com.edusys.modules.scheduling.entity.Schedule;
import com.edusys.modules.scheduling.entity.TimeSlot;
import com.edusys.modules.scheduling.mapper.ScheduleMapper;
import com.edusys.modules.scheduling.repository.CourseSectionRepository;
import com.edusys.modules.scheduling.repository.ScheduleRepository;
import com.edusys.modules.scheduling.repository.TimeSlotRepository;
import com.edusys.modules.scheduling.service.ScheduleService;
import com.edusys.modules.staff.entity.Employee;
import com.edusys.modules.staff.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final CourseSectionRepository courseSectionRepository;
    private final EmployeeRepository employeeRepository;
    private final RoomRepository roomRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final ScheduleMapper scheduleMapper;

    @Override
    public List<ScheduleResponse> getByCourseSection(UUID courseSectionId) {
        return scheduleRepository.findByCourseSectionId(courseSectionId).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ScheduleResponse> getByLecturer(UUID lecturerId) {
        return scheduleRepository.findByLecturerId(lecturerId).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ScheduleResponse> getByRoom(UUID roomId) {
        return scheduleRepository.findByRoomId(roomId).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ScheduleResponse> getByDate(LocalDate date) {
        return scheduleRepository.findByDate(date).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ScheduleResponse create(ScheduleRequest request) {
        Schedule entity = scheduleMapper.toEntity(request);
        mapRelationships(request, entity);
        return scheduleMapper.toResponse(scheduleRepository.save(entity));
    }

    @Override
    @Transactional
    public ScheduleResponse update(UUID id, ScheduleRequest request) {
        Schedule entity = scheduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Schedule not found with id: " + id));
        
        scheduleMapper.updateEntity(request, entity);
        mapRelationships(request, entity);
        return scheduleMapper.toResponse(scheduleRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Schedule entity = scheduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Schedule not found with id: " + id));
        scheduleRepository.delete(entity);
    }

    private void mapRelationships(ScheduleRequest request, Schedule entity) {
        if (request.getCourseSectionId() != null) {
            CourseSection section = courseSectionRepository.findById(request.getCourseSectionId())
                    .orElseThrow(() -> new EntityNotFoundException("Course Section not found"));
            entity.setCourseSection(section);
        }
        if (request.getLecturerId() != null) {
            Employee lecturer = employeeRepository.findById(request.getLecturerId())
                    .orElseThrow(() -> new EntityNotFoundException("Lecturer not found"));
            entity.setLecturer(lecturer);
        }
        if (request.getRoomId() != null) {
            Room room = roomRepository.findById(request.getRoomId())
                    .orElseThrow(() -> new EntityNotFoundException("Room not found"));
            entity.setRoom(room);
        }
        if (request.getTimeSlotId() != null) {
            TimeSlot slot = timeSlotRepository.findById(request.getTimeSlotId())
                    .orElseThrow(() -> new EntityNotFoundException("Time Slot not found"));
            entity.setTimeSlot(slot);
        }
    }
}
