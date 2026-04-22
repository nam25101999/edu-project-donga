package com.edusys.modules.staff.service;

import com.edusys.modules.staff.dto.request.DepartmentRequest;
import com.edusys.modules.staff.dto.response.DepartmentResponse;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {
    List<DepartmentResponse> getAll();
    DepartmentResponse getById(UUID id);
    DepartmentResponse create(DepartmentRequest request);
    DepartmentResponse update(UUID id, DepartmentRequest request);
    void delete(UUID id);
}
