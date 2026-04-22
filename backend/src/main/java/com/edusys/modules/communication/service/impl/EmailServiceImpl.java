package com.edusys.modules.communication.service.impl;

import com.edusys.modules.communication.dto.EmailQueueRequest;
import com.edusys.modules.communication.dto.EmailQueueResponse;
import com.edusys.modules.communication.dto.EmailTemplateRequest;
import com.edusys.modules.communication.dto.EmailTemplateResponse;
import com.edusys.modules.communication.entity.EmailLog;
import com.edusys.modules.communication.entity.EmailQueue;
import com.edusys.modules.communication.entity.EmailTemplate;
import com.edusys.modules.communication.mapper.EmailQueueMapper;
import com.edusys.modules.communication.mapper.EmailTemplateMapper;
import com.edusys.modules.communication.repository.EmailLogRepository;
import com.edusys.modules.communication.repository.EmailQueueRepository;
import com.edusys.modules.communication.repository.EmailTemplateRepository;
import com.edusys.modules.communication.service.EmailService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {

    private final EmailTemplateRepository templateRepository;
    private final EmailQueueRepository queueRepository;
    private final EmailLogRepository logRepository;
    private final EmailTemplateMapper templateMapper;
    private final EmailQueueMapper queueMapper;

    @Override
    @Transactional
    public EmailTemplateResponse createTemplate(EmailTemplateRequest request) {
        EmailTemplate entity = templateMapper.toEntity(request);
        return templateMapper.toResponse(templateRepository.save(entity));
    }

    @Override
    @Transactional
    public EmailQueueResponse queueEmail(EmailQueueRequest request) {
        EmailTemplate template = templateRepository.findById(request.getTemplateId())
                .orElseThrow(() -> new EntityNotFoundException("Email Template not found"));

        EmailQueue entity = queueMapper.toEntity(request);
        entity.setTemplate(template);
        entity.setStatus(0); // PENDING
        entity.setRetryCount(0);
        
        return queueMapper.toResponse(queueRepository.save(entity));
    }

    @Override
    @Transactional
    public void sendPendingEmails() {
        List<EmailQueue> pending = queueRepository.findByStatus(0);
        for (EmailQueue item : pending) {
            sendEmail(item.getId());
        }
    }

    @Override
    @Transactional
    public void sendEmail(UUID queueId) {
        EmailQueue item = queueRepository.findById(queueId)
                .orElseThrow(() -> new EntityNotFoundException("Email Queue item not found"));

        try {
            log.info("Sending email to: {}", item.getRecipientEmail());
            // Real SMTP sending logic would go here
            
            // Mark as sent
            item.setStatus(1); // SENT
            queueRepository.save(item);

            // Log delivery
            EmailLog emailLog = EmailLog.builder()
                    .template(item.getTemplate())
                    .recipientEmail(item.getRecipientEmail())
                    .subject(item.getTemplate().getSubject())
                    .bodyHtml(item.getTemplate().getBodyHtml())
                    .status(1) // SUCCESS
                    .sentAt(LocalDateTime.now())
                    .build();
            logRepository.save(emailLog);

        } catch (Exception e) {
            log.error("Failed to send email to: {}", item.getRecipientEmail(), e);
            item.setStatus(2); // FAILED
            item.setRetryCount(item.getRetryCount() + 1);
            queueRepository.save(item);
        }
    }

    @Override
    @Transactional
    public void sendPasswordResetEmail(String to, String token) {
        log.info("--- EMAIL SIMULATION ---");
        log.info("To: {}", to);
        log.info("Subject: Password Reset Request");
        log.info("Body: Your reset token is: {}", token);
        log.info("Link: http://localhost:8080/api/auth/reset-password?token={}", token);
        log.info("------------------------");
        
        // In a real environment, you would use javaMailSender.send(...)
    }
}
