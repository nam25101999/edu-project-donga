package com.edusys.modules.grading.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.grading.dto.request.StudentComponentGradeRequest;
import com.edusys.modules.grading.dto.response.StudentComponentGradeResponse;
import com.edusys.modules.grading.dto.response.StudentSummaryResponse;
import com.edusys.modules.grading.service.StudentGradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/student-grades")
@RequiredArgsConstructor
public class StudentGradeController {

    private final StudentGradeService studentGradeService;

    @GetMapping("/registration/{registrationId}")
    public ResponseEntity<ApiResponse<List<StudentComponentGradeResponse>>> getByRegistration(@PathVariable("registrationId") UUID registrationId) {
        return ResponseEntity.ok(ApiResponse.success(studentGradeService.getScoresByRegistration(registrationId)));
    }

    @PostMapping("/input")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<StudentComponentGradeResponse>> inputScore(@Valid @RequestBody StudentComponentGradeRequest request) {
        return ResponseEntity.ok(ApiResponse.success(studentGradeService.inputScore(request)));
    }

    @PostMapping("/calculate/{registrationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<StudentSummaryResponse>> calculate(@PathVariable("registrationId") UUID registrationId) {
        return ResponseEntity.ok(ApiResponse.success(studentGradeService.calculateFinalGrade(registrationId)));
    }

    @GetMapping("/summary/{registrationId}")
    public ResponseEntity<ApiResponse<StudentSummaryResponse>> getSummary(@PathVariable("registrationId") UUID registrationId) {
        return ResponseEntity.ok(ApiResponse.success(studentGradeService.getSummary(registrationId)));
    }
}
