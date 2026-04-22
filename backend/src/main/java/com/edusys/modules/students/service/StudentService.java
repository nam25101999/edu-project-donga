package com.edusys.modules.students.service;

import com.edusys.modules.students.dto.request.StudentRequest;
import com.edusys.modules.students.dto.response.StudentResponse;

import java.util.List;
import java.util.UUID;

public interface StudentService {
    List<StudentResponse> getAll();
    List<StudentResponse> getByClassId(UUID classId);
    StudentResponse getById(UUID id);
    StudentResponse getByCode(String code);
    StudentResponse create(StudentRequest request);
    StudentResponse update(UUID id, StudentRequest request);
    void delete(UUID id);
    
    
    // Additional student-specific logic
    void updateStatus(UUID studentId, String statusCode, String reason);

    // Import/Export
    byte[] exportToExcel(UUID classId);
    com.edusys.modules.students.dto.response.ImportResponse importFromExcel(UUID classId, org.springframework.web.multipart.MultipartFile file);
}
