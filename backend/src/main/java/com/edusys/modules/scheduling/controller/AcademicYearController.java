package com.edusys.modules.scheduling.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.scheduling.dto.request.AcademicYearRequest;
import com.edusys.modules.scheduling.dto.response.AcademicYearResponse;
import com.edusys.modules.scheduling.service.AcademicYearService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/academic-years")
@RequiredArgsConstructor
public class AcademicYearController {

    private final AcademicYearService academicYearService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AcademicYearResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(academicYearService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(academicYearService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> create(@Valid @RequestBody AcademicYearRequest request) {
        return ResponseEntity.ok(ApiResponse.success(academicYearService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<AcademicYearResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody AcademicYearRequest request) {
        return ResponseEntity.ok(ApiResponse.success(academicYearService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        academicYearService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
