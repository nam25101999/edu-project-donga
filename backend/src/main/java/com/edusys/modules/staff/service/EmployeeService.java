package com.edusys.modules.staff.service;

import com.edusys.modules.staff.dto.request.EmployeeRequest;
import com.edusys.modules.staff.dto.response.EmployeeResponse;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {
    List<EmployeeResponse> getAll();
    List<EmployeeResponse> getByDepartmentId(UUID departmentId);
    EmployeeResponse getById(UUID id);
    EmployeeResponse getByEmployeeCode(String employeeCode);
    EmployeeResponse create(EmployeeRequest request);
    EmployeeResponse update(UUID id, EmployeeRequest request);
    void delete(UUID id);
}
