package com.edusys.modules.system.service.impl;

import com.edusys.modules.system.dto.SystemLogResponse;
import com.edusys.modules.system.entity.SystemLog;
import com.edusys.modules.system.mapper.SystemLogMapper;
import com.edusys.modules.system.repository.SystemLogRepository;
import com.edusys.modules.system.service.SystemLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SystemLogServiceImpl implements SystemLogService {

    private final SystemLogRepository systemLogRepository;
    private final SystemLogMapper systemLogMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<SystemLogResponse> getLogs(Pageable pageable) {
        return systemLogRepository.findAll(pageable)
                .map(systemLogMapper::toResponse);
    }

    @Override
    @Transactional
    public void logAction(String action, String entityName, String entityId, String oldValue, String newValue, String clientIp, String description) {
        SystemLog log = SystemLog.builder()
                .action(action)
                .entityName(entityName)
                .entityId(entityId)
                .oldValue(oldValue)
                .newValue(newValue)
                .clientIp(clientIp)
                .description(description)
                .build();
        systemLogRepository.save(log);
    }
}
