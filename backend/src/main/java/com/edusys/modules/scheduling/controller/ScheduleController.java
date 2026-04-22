package com.edusys.modules.scheduling.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.scheduling.dto.request.ScheduleRequest;
import com.edusys.modules.scheduling.dto.response.ScheduleResponse;
import com.edusys.modules.scheduling.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping("/course-section/{courseSectionId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByCourseSection(@PathVariable("courseSectionId") UUID courseSectionId) {
        return ResponseEntity.ok(ApiResponse.success(scheduleService.getByCourseSection(courseSectionId)));
    }

    @GetMapping("/lecturer/{lecturerId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByLecturer(@PathVariable("lecturerId") UUID lecturerId) {
        return ResponseEntity.ok(ApiResponse.success(scheduleService.getByLecturer(lecturerId)));
    }

    @GetMapping("/room/{roomId}")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByRoom(@PathVariable("roomId") UUID roomId) {
        return ResponseEntity.ok(ApiResponse.success(scheduleService.getByRoom(roomId)));
    }

    @GetMapping("/date")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(ApiResponse.success(scheduleService.getByDate(date)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<ScheduleResponse>> create(@Valid @RequestBody ScheduleRequest request) {
        return ResponseEntity.ok(ApiResponse.success(scheduleService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<ScheduleResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody ScheduleRequest request) {
        return ResponseEntity.ok(ApiResponse.success(scheduleService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        scheduleService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
