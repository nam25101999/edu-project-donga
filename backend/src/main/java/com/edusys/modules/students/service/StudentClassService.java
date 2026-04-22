package com.edusys.modules.students.service;

import com.edusys.modules.students.dto.request.StudentClassRequest;
import com.edusys.modules.students.dto.response.StudentClassResponse;

import java.util.List;
import java.util.UUID;

public interface StudentClassService {
    List<StudentClassResponse> getAll();
    List<StudentClassResponse> getByDepartmentId(UUID departmentId);
    List<StudentClassResponse> getByMajorId(UUID majorId);
    StudentClassResponse getById(UUID id);
    StudentClassResponse create(StudentClassRequest request);
    StudentClassResponse update(UUID id, StudentClassRequest request);
    void delete(UUID id);
}
