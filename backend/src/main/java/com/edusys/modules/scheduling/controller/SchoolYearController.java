package com.edusys.modules.scheduling.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.scheduling.dto.request.SchoolYearRequest;
import com.edusys.modules.scheduling.dto.response.SchoolYearResponse;
import com.edusys.modules.scheduling.service.SchoolYearService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/school-years")
@RequiredArgsConstructor
public class SchoolYearController {

    private final SchoolYearService schoolYearService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SchoolYearResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(schoolYearService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SchoolYearResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(schoolYearService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SchoolYearResponse>> create(@Valid @RequestBody SchoolYearRequest request) {
        return ResponseEntity.ok(ApiResponse.success(schoolYearService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SchoolYearResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody SchoolYearRequest request) {
        return ResponseEntity.ok(ApiResponse.success(schoolYearService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        schoolYearService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
