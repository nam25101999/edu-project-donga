package com.edusys.modules.academic.service;

import com.edusys.modules.academic.dto.request.MajorRequest;
import com.edusys.modules.academic.dto.response.MajorResponse;

import java.util.List;
import java.util.UUID;

public interface MajorService {
    List<MajorResponse> getAll();
    List<MajorResponse> getByDepartmentId(UUID departmentId);
    MajorResponse getById(UUID id);
    MajorResponse getByCode(String code);
    MajorResponse create(MajorRequest request);
    MajorResponse update(UUID id, MajorRequest request);
    void delete(UUID id);
}
