package com.edusys.modules.grading.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.grading.dto.request.GradeComponentRequest;
import com.edusys.modules.grading.dto.response.GradeComponentResponse;
import com.edusys.modules.grading.service.GradeComponentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/grade-components")
@RequiredArgsConstructor
public class GradeComponentController {

    private final GradeComponentService gradeComponentService;

    @GetMapping("/section/{sectionId}")
    public ResponseEntity<ApiResponse<List<GradeComponentResponse>>> getBySection(@PathVariable("sectionId") UUID sectionId) {
        return ResponseEntity.ok(ApiResponse.success(gradeComponentService.getBySection(sectionId)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<GradeComponentResponse>> create(@Valid @RequestBody GradeComponentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(gradeComponentService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<GradeComponentResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody GradeComponentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(gradeComponentService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        gradeComponentService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
