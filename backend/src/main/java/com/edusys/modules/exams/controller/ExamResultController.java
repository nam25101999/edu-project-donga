package com.edusys.modules.exams.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.exams.dto.request.ExamResultRequest;
import com.edusys.modules.exams.dto.response.ExamResultResponse;
import com.edusys.modules.exams.service.ExamGradingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/exam-results")
@RequiredArgsConstructor
public class ExamResultController {

    private final ExamGradingService gradingService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'GIANGVIEN')")
    public ResponseEntity<ApiResponse<ExamResultResponse>> inputScore(@Valid @RequestBody ExamResultRequest request) {
        return ResponseEntity.ok(ApiResponse.success(gradingService.inputScore(request)));
    }

    @PatchMapping("/{id}/lock")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<Void>> lockResult(@PathVariable("id") UUID id) {
        gradingService.lockResult(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
