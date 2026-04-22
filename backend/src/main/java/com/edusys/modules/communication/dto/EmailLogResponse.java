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
public class EmailLogResponse {
    private UUID id;
    private EmailTemplateResponse template;
    private String senderEmail;
    private String recipientEmail;
    private String subject;
    private String bodyHtml;
    private Integer status;
    private String errorMessage;
    private LocalDateTime sentAt;
}
