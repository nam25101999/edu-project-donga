package com.edusys.modules.graduation.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.graduation.dto.*;
import com.edusys.modules.graduation.service.GraduationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/graduation")
@RequiredArgsConstructor
public class GraduationController {

    private final GraduationService graduationService;

    @PostMapping("/conditions")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<GraduationConditionResponse>> createCondition(@Valid @RequestBody GraduationConditionRequest request) {
        return ResponseEntity.ok(ApiResponse.success(graduationService.createCondition(request)));
    }

    @GetMapping("/conditions")
    public ResponseEntity<ApiResponse<List<GraduationConditionResponse>>> getAllConditions() {
        return ResponseEntity.ok(ApiResponse.success(graduationService.getAllConditions()));
    }

    @GetMapping("/check/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'STUDENT')")
    public ResponseEntity<ApiResponse<EligibilityCheckResponse>> checkEligibility(@PathVariable("studentId") UUID studentId) {
        return ResponseEntity.ok(ApiResponse.success(graduationService.checkEligibility(studentId)));
    }

    @PostMapping("/results")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<GraduationResultResponse>> recordResult(@Valid @RequestBody GraduationResultRequest request) {
        return ResponseEntity.ok(ApiResponse.success(graduationService.recordResult(request)));
    }

    @GetMapping("/results/{studentId}")
    public ResponseEntity<ApiResponse<GraduationResultResponse>> getResult(@PathVariable("studentId") UUID studentId) {
        return ResponseEntity.ok(ApiResponse.success(graduationService.getResult(studentId)));
    }
}
