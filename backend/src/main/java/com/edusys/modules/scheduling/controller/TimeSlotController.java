package com.edusys.modules.scheduling.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.scheduling.dto.request.TimeSlotRequest;
import com.edusys.modules.scheduling.dto.response.TimeSlotResponse;
import com.edusys.modules.scheduling.service.TimeSlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/time-slots")
@RequiredArgsConstructor
public class TimeSlotController {

    private final TimeSlotService timeSlotService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TimeSlotResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(timeSlotService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TimeSlotResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(timeSlotService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<TimeSlotResponse>> create(@Valid @RequestBody TimeSlotRequest request) {
        return ResponseEntity.ok(ApiResponse.success(timeSlotService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<TimeSlotResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody TimeSlotRequest request) {
        return ResponseEntity.ok(ApiResponse.success(timeSlotService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        timeSlotService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
