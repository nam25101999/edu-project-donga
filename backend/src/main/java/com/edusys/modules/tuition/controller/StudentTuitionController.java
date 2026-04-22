package com.edusys.modules.tuition.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.tuition.dto.request.StudentTuitionRequest;
import com.edusys.modules.tuition.dto.response.StudentTuitionResponse;
import com.edusys.modules.tuition.service.StudentTuitionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/student-tuition")
@RequiredArgsConstructor
public class StudentTuitionController {

    private final StudentTuitionService studentTuitionService;

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<StudentTuitionResponse>>> getByStudent(@PathVariable("studentId") UUID studentId) {
        return ResponseEntity.ok(ApiResponse.success(studentTuitionService.getByStudent(studentId)));
    }

    @GetMapping("/student/{studentId}/semester/{semesterId}")
    public ResponseEntity<ApiResponse<StudentTuitionResponse>> getByStudentAndSemester(
            @PathVariable("studentId") UUID studentId, @PathVariable("semesterId") UUID semesterId) {
        return ResponseEntity.ok(ApiResponse.success(studentTuitionService.getByStudentAndSemester(studentId, semesterId)));
    }

    @PostMapping("/calculate")
    @PreAuthorize("hasAnyRole('ADMIN', 'KE_TOAN')")
    public ResponseEntity<ApiResponse<StudentTuitionResponse>> calculateTuition(
            @RequestParam UUID studentId, @RequestParam UUID semesterId) {
        return ResponseEntity.ok(ApiResponse.success(studentTuitionService.calculateTuition(studentId, semesterId)));
    }

    @PutMapping("/{id}/deductions")
    @PreAuthorize("hasAnyRole('ADMIN', 'KE_TOAN')")
    public ResponseEntity<ApiResponse<StudentTuitionResponse>> updateDeductions(
            @PathVariable("id") UUID id, @Valid @RequestBody StudentTuitionRequest request) {
        return ResponseEntity.ok(ApiResponse.success(studentTuitionService.updateDeductions(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        studentTuitionService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
