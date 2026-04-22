package com.edusys.modules.communication.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.communication.dto.EmailQueueRequest;
import com.edusys.modules.communication.dto.EmailQueueResponse;
import com.edusys.modules.communication.dto.EmailTemplateRequest;
import com.edusys.modules.communication.dto.EmailTemplateResponse;
import com.edusys.modules.communication.service.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/communication")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/templates")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<EmailTemplateResponse>> createTemplate(@Valid @RequestBody EmailTemplateRequest request) {
        return ResponseEntity.ok(ApiResponse.success(emailService.createTemplate(request)));
    }

    @PostMapping("/queue")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<EmailQueueResponse>> queueEmail(@Valid @RequestBody EmailQueueRequest request) {
        return ResponseEntity.ok(ApiResponse.success(emailService.queueEmail(request)));
    }

    @PostMapping("/process")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> processQueue() {
        emailService.sendPendingEmails();
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/send/{queueId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> sendEmail(@PathVariable("queueId") UUID queueId) {
        emailService.sendEmail(queueId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
