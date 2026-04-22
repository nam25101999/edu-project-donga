package com.edusys.modules.exams.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.exams.dto.request.ExamRequest;
import com.edusys.modules.exams.dto.response.ExamResponse;
import com.edusys.modules.exams.service.ExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/exams")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<ExamResponse>> create(@Valid @RequestBody ExamRequest request) {
        return ResponseEntity.ok(ApiResponse.success(examService.createExam(request)));
    }

    @GetMapping("/semester/{semesterId}")
    public ResponseEntity<ApiResponse<List<ExamResponse>>> getBySemester(@PathVariable("semesterId") UUID semesterId) {
        return ResponseEntity.ok(ApiResponse.success(examService.getExamsBySemester(semesterId)));
    }
}
