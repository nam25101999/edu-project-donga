package com.edusys.modules.students.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.students.dto.request.StudentClassRequest;
import com.edusys.modules.students.dto.response.StudentClassResponse;
import com.edusys.modules.students.service.StudentClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/student-classes")
@RequiredArgsConstructor
public class StudentClassController {

    private final StudentClassService studentClassService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<List<StudentClassResponse>>> getAll(
            @RequestParam(name = "departmentId", required = false) UUID departmentId,
            @RequestParam(name = "majorId", required = false) UUID majorId
    ) {
        if (majorId != null) {
            return ResponseEntity.ok(ApiResponse.success(studentClassService.getByMajorId(majorId)));
        }
        if (departmentId != null) {
            return ResponseEntity.ok(ApiResponse.success(studentClassService.getByDepartmentId(departmentId)));
        }
        return ResponseEntity.ok(ApiResponse.success(studentClassService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<StudentClassResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(studentClassService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<StudentClassResponse>> create(@Valid @RequestBody StudentClassRequest request) {
        return ResponseEntity.ok(ApiResponse.success(studentClassService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<StudentClassResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody StudentClassRequest request) {
        return ResponseEntity.ok(ApiResponse.success(studentClassService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        studentClassService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
