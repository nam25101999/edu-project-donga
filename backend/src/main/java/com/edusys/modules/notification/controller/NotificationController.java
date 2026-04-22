package com.edusys.modules.notification.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.notification.dto.NotificationRequest;
import com.edusys.modules.notification.dto.NotificationResponse;
import com.edusys.modules.notification.dto.UserNotificationResponse;
import com.edusys.modules.notification.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<NotificationResponse>> create(@Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.ok(ApiResponse.success(notificationService.create(request)));
    }

    @PostMapping("/{id}/broadcast")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<Void>> broadcast(@PathVariable("id") UUID id) {
        notificationService.broadcast(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<UserNotificationResponse>>> getMyNotifications(@RequestParam UUID userId) {
        // In a real system, the userId would come from the authentication context
        return ResponseEntity.ok(ApiResponse.success(notificationService.getMyNotifications(userId)));
    }

    @PatchMapping("/{userNotificationId}/read")
    public ResponseEntity<ApiResponse<Void>> markAsRead(@PathVariable("userNotificationId") UUID userNotificationId) {
        notificationService.markAsRead(userNotificationId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
