package com.edusys.modules.system.service;

import com.edusys.modules.system.dto.SystemSettingRequest;
import com.edusys.modules.system.dto.SystemSettingResponse;

import java.util.List;
import java.util.UUID;

public interface SystemSettingService {
    List<SystemSettingResponse> getAll();
    SystemSettingResponse getByKey(String key);
    SystemSettingResponse update(String key, String value);
    SystemSettingResponse create(SystemSettingRequest request);
}
