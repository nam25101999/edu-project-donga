package com.edusys.modules.notification.dto;

import com.edusys.modules.users.dto.response.UserResponse;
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
public class UserNotificationResponse {
    private UUID id;
    private UserResponse user;
    private NotificationResponse notification;
    private Boolean isRead;
    private LocalDateTime readAt;
    private LocalDateTime createdAt;
}
