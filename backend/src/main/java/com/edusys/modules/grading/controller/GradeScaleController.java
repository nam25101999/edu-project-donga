package com.edusys.modules.grading.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.grading.dto.request.GradeScaleRequest;
import com.edusys.modules.grading.dto.response.GradeScaleResponse;
import com.edusys.modules.grading.service.GradeScaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/grade-scales")
@RequiredArgsConstructor
public class GradeScaleController {

    private final GradeScaleService gradeScaleService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<GradeScaleResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(gradeScaleService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GradeScaleResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(gradeScaleService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<GradeScaleResponse>> create(@Valid @RequestBody GradeScaleRequest request) {
        return ResponseEntity.ok(ApiResponse.success(gradeScaleService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<GradeScaleResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody GradeScaleRequest request) {
        return ResponseEntity.ok(ApiResponse.success(gradeScaleService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        gradeScaleService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
