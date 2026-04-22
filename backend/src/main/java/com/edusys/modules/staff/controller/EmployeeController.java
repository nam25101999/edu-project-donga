package com.edusys.modules.staff.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.staff.dto.request.EmployeeRequest;
import com.edusys.modules.staff.dto.response.EmployeeResponse;
import com.edusys.modules.staff.service.EmployeeService;
import com.edusys.core.annotation.Loggable;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAll(@RequestParam(name = "departmentId", required = false) UUID departmentId) {
        if (departmentId != null) {
            return ResponseEntity.ok(ApiResponse.success(employeeService.getByDepartmentId(departmentId)));
        }
        return ResponseEntity.ok(ApiResponse.success(employeeService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.getById(id)));
    }

    @GetMapping("/code/{code}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getByCode(@PathVariable("code") String code) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.getByEmployeeCode(code)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Loggable(value = "Tiếp nhận nhân viên mới", action = "CREATE", entity = "EMPLOYEE")
    public ResponseEntity<ApiResponse<EmployeeResponse>> create(@Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Loggable(value = "Cập nhật hồ sơ nhân viên", action = "UPDATE", entity = "EMPLOYEE")
    public ResponseEntity<ApiResponse<EmployeeResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Loggable(value = "Thanh lý hợp đồng/Xóa nhân viên", action = "DELETE", entity = "EMPLOYEE")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        employeeService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
