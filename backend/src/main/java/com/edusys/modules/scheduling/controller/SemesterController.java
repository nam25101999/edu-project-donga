package com.edusys.modules.scheduling.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.scheduling.dto.request.SemesterRequest;
import com.edusys.modules.scheduling.dto.response.SemesterResponse;
import com.edusys.modules.scheduling.service.SemesterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/semesters")
@RequiredArgsConstructor
public class SemesterController {

    private final SemesterService semesterService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SemesterResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(semesterService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SemesterResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(semesterService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SemesterResponse>> create(@Valid @RequestBody SemesterRequest request) {
        return ResponseEntity.ok(ApiResponse.success(semesterService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SemesterResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody SemesterRequest request) {
        return ResponseEntity.ok(ApiResponse.success(semesterService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        semesterService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
