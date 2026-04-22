package com.edusys.modules.students.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.students.dto.request.StudentRequest;
import com.edusys.modules.students.dto.response.StudentResponse;
import com.edusys.modules.students.service.StudentService;
import com.edusys.core.annotation.Loggable;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'GIANGVIEN')")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getAll(@RequestParam(name = "classId", required = false) UUID classId) {
        if (classId != null) {
            return ResponseEntity.ok(ApiResponse.success(studentService.getByClassId(classId)));
        }
        return ResponseEntity.ok(ApiResponse.success(studentService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'GIANGVIEN', 'SINHVIEN')")
    public ResponseEntity<ApiResponse<StudentResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(studentService.getById(id)));
    }

    @GetMapping("/code/{code}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'GIANGVIEN')")
    public ResponseEntity<ApiResponse<StudentResponse>> getByCode(@PathVariable("code") String code) {
        return ResponseEntity.ok(ApiResponse.success(studentService.getByCode(code)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    @Loggable(value = "Tạo mới sinh viên", action = "CREATE", entity = "STUDENT")
    public ResponseEntity<ApiResponse<StudentResponse>> create(@Valid @RequestBody StudentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(studentService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    @Loggable(value = "Cập nhật thông tin sinh viên", action = "UPDATE", entity = "STUDENT")
    public ResponseEntity<ApiResponse<StudentResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody StudentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(studentService.update(id, request)));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    @Loggable(value = "Cập nhật trạng thái sinh viên", action = "UPDATE", entity = "STUDENT")
    public ResponseEntity<ApiResponse<Void>> updateStatus(
            @PathVariable("id") UUID id,
            @RequestParam String statusCode,
            @RequestParam(name = "reason", required = false) String reason) {
        studentService.updateStatus(id, statusCode, reason);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Loggable(value = "Xóa sinh viên", action = "DELETE", entity = "STUDENT")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        studentService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping("/export/class/{classId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU', 'GIANGVIEN')")
    public ResponseEntity<byte[]> exportToExcel(@PathVariable("classId") UUID classId) {
        byte[] data = studentService.exportToExcel(classId);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=students.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
    }

    @PostMapping("/import/class/{classId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    @Loggable(value = "Nhập sinh viên từ Excel", action = "IMPORT", entity = "STUDENT")
    public ResponseEntity<ApiResponse<com.edusys.modules.students.dto.response.ImportResponse>> importFromExcel(
            @PathVariable("classId") UUID classId,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(ApiResponse.success(studentService.importFromExcel(classId, file)));
    }
}
