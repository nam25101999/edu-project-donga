package com.edusys.modules.system.service.impl;

import com.edusys.modules.system.dto.SystemSettingRequest;
import com.edusys.modules.system.dto.SystemSettingResponse;
import com.edusys.modules.system.entity.SystemSetting;
import com.edusys.modules.system.mapper.SystemSettingMapper;
import com.edusys.modules.system.repository.SystemSettingRepository;
import com.edusys.modules.system.service.SystemSettingService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SystemSettingServiceImpl implements SystemSettingService {

    private final SystemSettingRepository systemSettingRepository;
    private final SystemSettingMapper systemSettingMapper;

    @Override
    public List<SystemSettingResponse> getAll() {
        return systemSettingRepository.findAll().stream()
                .map(systemSettingMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SystemSettingResponse getByKey(String key) {
        return systemSettingRepository.findBySettingKey(key)
                .map(systemSettingMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Setting not found for key: " + key));
    }

    @Override
    @Transactional
    public SystemSettingResponse update(String key, String value) {
        SystemSetting entity = systemSettingRepository.findBySettingKey(key)
                .orElseThrow(() -> new EntityNotFoundException("Setting not found for key: " + key));
        entity.setSettingValue(value);
        return systemSettingMapper.toResponse(systemSettingRepository.save(entity));
    }

    @Override
    @Transactional
    public SystemSettingResponse create(SystemSettingRequest request) {
        SystemSetting entity = systemSettingMapper.toEntity(request);
        return systemSettingMapper.toResponse(systemSettingRepository.save(entity));
    }
}
