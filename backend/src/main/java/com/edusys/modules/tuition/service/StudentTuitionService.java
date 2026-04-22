package com.edusys.modules.tuition.service;

import com.edusys.modules.tuition.dto.request.StudentTuitionRequest;
import com.edusys.modules.tuition.dto.response.StudentTuitionResponse;

import java.util.List;
import java.util.UUID;

public interface StudentTuitionService {
    List<StudentTuitionResponse> getByStudent(UUID studentId);
    StudentTuitionResponse getByStudentAndSemester(UUID studentId, UUID semesterId);
    StudentTuitionResponse calculateTuition(UUID studentId, UUID semesterId);
    StudentTuitionResponse updateDeductions(UUID id, StudentTuitionRequest request);
    void delete(UUID id);
}
