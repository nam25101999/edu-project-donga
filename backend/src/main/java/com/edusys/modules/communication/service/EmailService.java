package com.edusys.modules.communication.service;

import com.edusys.modules.communication.dto.EmailQueueRequest;
import com.edusys.modules.communication.dto.EmailQueueResponse;
import com.edusys.modules.communication.dto.EmailTemplateRequest;
import com.edusys.modules.communication.dto.EmailTemplateResponse;

import java.util.List;
import java.util.UUID;

public interface EmailService {
    EmailTemplateResponse createTemplate(EmailTemplateRequest request);
    EmailQueueResponse queueEmail(EmailQueueRequest request);
    void sendPendingEmails();
    void sendEmail(UUID queueId);
    void sendPasswordResetEmail(String to, String token);
}
