package com.edusys.modules.academic.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.academic.dto.request.MajorRequest;
import com.edusys.modules.academic.dto.response.MajorResponse;
import com.edusys.modules.academic.service.MajorService;
import com.edusys.core.annotation.Loggable;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/majors")
@RequiredArgsConstructor
public class MajorController {

    private final MajorService majorService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'GIANGVIEN', 'SINHVIEN')")
    public ResponseEntity<ApiResponse<List<MajorResponse>>> getAll(@RequestParam(name = "departmentId", required = false) UUID departmentId) {
        if (departmentId != null) {
            return ResponseEntity.ok(ApiResponse.success(majorService.getByDepartmentId(departmentId)));
        }
        return ResponseEntity.ok(ApiResponse.success(majorService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'GIANGVIEN', 'SINHVIEN')")
    public ResponseEntity<ApiResponse<MajorResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(majorService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Loggable(value = "Tạo mới ngành học", action = "CREATE", entity = "MAJOR")
    public ResponseEntity<ApiResponse<MajorResponse>> create(@Valid @RequestBody MajorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(majorService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Loggable(value = "Cập nhật ngành học", action = "UPDATE", entity = "MAJOR")
    public ResponseEntity<ApiResponse<MajorResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody MajorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(majorService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Loggable(value = "Xóa ngành học", action = "DELETE", entity = "MAJOR")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        majorService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
