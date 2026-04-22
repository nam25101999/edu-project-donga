package com.edusys.modules.notification.service;

import com.edusys.modules.notification.dto.NotificationRequest;
import com.edusys.modules.notification.dto.NotificationResponse;
import com.edusys.modules.notification.dto.UserNotificationResponse;

import java.util.List;
import java.util.UUID;

public interface NotificationService {
    NotificationResponse create(NotificationRequest request);
    void broadcast(UUID notificationId);
    List<UserNotificationResponse> getMyNotifications(UUID userId);
    void markAsRead(UUID userNotificationId);
}
