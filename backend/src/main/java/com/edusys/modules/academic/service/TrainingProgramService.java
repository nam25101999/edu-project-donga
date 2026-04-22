package com.edusys.modules.academic.service;

import com.edusys.modules.academic.dto.request.TrainingProgramRequest;
import com.edusys.modules.academic.dto.response.TrainingProgramResponse;

import java.util.List;
import java.util.UUID;

public interface TrainingProgramService {
    List<TrainingProgramResponse> getAll();
    List<TrainingProgramResponse> getByDepartmentId(UUID departmentId);
    TrainingProgramResponse getById(UUID id);
    TrainingProgramResponse getByCode(String code);
    TrainingProgramResponse create(TrainingProgramRequest request);
    TrainingProgramResponse update(UUID id, TrainingProgramRequest request);
    void delete(UUID id);
    List<com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse> getCoursesByProgramId(UUID programId);
    
    TrainingProgramResponse getByMajorId(UUID majorId);

    com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse assignCourseToProgram(UUID programId, com.edusys.modules.academic.dto.request.TrainingProgramCourseRequest request);
    com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse updateCourseInProgram(UUID programId, UUID mappingId, com.edusys.modules.academic.dto.request.TrainingProgramCourseRequest request);
    void removeCourseFromProgram(UUID programId, UUID mappingId);
}
