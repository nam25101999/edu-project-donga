package com.edusys.modules.tuition.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.tuition.dto.request.TuitionFeeRequest;
import com.edusys.modules.tuition.dto.response.TuitionFeeResponse;
import com.edusys.modules.tuition.service.TuitionFeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tuition-fees")
@RequiredArgsConstructor
public class TuitionFeeController {

    private final TuitionFeeService tuitionFeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TuitionFeeResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(tuitionFeeService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TuitionFeeResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(tuitionFeeService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<TuitionFeeResponse>> create(@Valid @RequestBody TuitionFeeRequest request) {
        return ResponseEntity.ok(ApiResponse.success(tuitionFeeService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<TuitionFeeResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody TuitionFeeRequest request) {
        return ResponseEntity.ok(ApiResponse.success(tuitionFeeService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        tuitionFeeService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
