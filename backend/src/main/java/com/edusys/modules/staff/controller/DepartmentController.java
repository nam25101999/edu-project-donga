package com.edusys.modules.staff.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.staff.dto.request.DepartmentRequest;
import com.edusys.modules.staff.dto.response.DepartmentResponse;
import com.edusys.modules.staff.service.DepartmentService;
import com.edusys.core.annotation.Loggable;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartmentResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(departmentService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(departmentService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Loggable(value = "Tạo mới Khoa/Phòng ban", action = "CREATE", entity = "DEPARTMENT")
    public ResponseEntity<ApiResponse<DepartmentResponse>> create(@Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(departmentService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Loggable(value = "Cập nhật Khoa/Phòng ban", action = "UPDATE", entity = "DEPARTMENT")
    public ResponseEntity<ApiResponse<DepartmentResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(departmentService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Loggable(value = "Xóa Khoa/Phòng ban", action = "DELETE", entity = "DEPARTMENT")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        departmentService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
