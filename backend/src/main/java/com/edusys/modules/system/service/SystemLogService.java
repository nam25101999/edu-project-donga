package com.edusys.modules.system.service;

import com.edusys.modules.system.dto.SystemLogResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SystemLogService {
    Page<SystemLogResponse> getLogs(Pageable pageable);
    void logAction(String action, String entityName, String entityId, String oldValue, String newValue, String clientIp, String description);
}
