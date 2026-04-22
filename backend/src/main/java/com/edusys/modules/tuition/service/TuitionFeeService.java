package com.edusys.modules.tuition.service;

import com.edusys.modules.tuition.dto.request.TuitionFeeRequest;
import com.edusys.modules.tuition.dto.response.TuitionFeeResponse;

import java.util.List;
import java.util.UUID;

public interface TuitionFeeService {
    List<TuitionFeeResponse> getAll();
    TuitionFeeResponse getById(UUID id);
    TuitionFeeResponse create(TuitionFeeRequest request);
    TuitionFeeResponse update(UUID id, TuitionFeeRequest request);
    void delete(UUID id);
}
