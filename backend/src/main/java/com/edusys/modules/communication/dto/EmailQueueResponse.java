package com.edusys.modules.communication.dto;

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
public class EmailQueueResponse {
    private UUID id;
    private String recipientEmail;
    private EmailTemplateResponse template;
    private Integer status;
    private Integer retryCount;
    private LocalDateTime scheduledAt;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
