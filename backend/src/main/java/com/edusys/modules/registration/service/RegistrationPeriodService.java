package com.edusys.modules.registration.service;

import com.edusys.modules.registration.dto.request.RegistrationPeriodRequest;
import com.edusys.modules.registration.dto.response.RegistrationPeriodResponse;

import java.util.List;
import java.util.UUID;

public interface RegistrationPeriodService {
    List<RegistrationPeriodResponse> getAll();
    RegistrationPeriodResponse getById(UUID id);
    RegistrationPeriodResponse create(RegistrationPeriodRequest request);
    RegistrationPeriodResponse update(UUID id, RegistrationPeriodRequest request);
    void delete(UUID id);
}
