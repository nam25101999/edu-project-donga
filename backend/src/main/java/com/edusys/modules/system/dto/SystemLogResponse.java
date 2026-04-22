package com.edusys.modules.system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemLogResponse {
    private UUID id;
    private String action;
    private String entityName;
    private String entityId;
    private String oldValue;
    private String newValue;
    private String clientIp;
    private String description;
    private LocalDateTime createdAt;
    private String createdBy;
}
