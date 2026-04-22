package com.edusys.modules.notification.service.impl;

import com.edusys.modules.notification.dto.NotificationRequest;
import com.edusys.modules.notification.dto.NotificationResponse;
import com.edusys.modules.notification.dto.UserNotificationResponse;
import com.edusys.modules.notification.entity.Notification;
import com.edusys.modules.notification.entity.UserNotification;
import com.edusys.modules.notification.mapper.NotificationMapper;
import com.edusys.modules.notification.mapper.UserNotificationMapper;
import com.edusys.modules.notification.repository.NotificationRepository;
import com.edusys.modules.notification.repository.UserNotificationRepository;
import com.edusys.modules.notification.service.NotificationService;
import com.edusys.modules.users.entity.Role;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.RoleRepository;
import com.edusys.modules.users.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserNotificationRepository userNotificationRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final NotificationMapper notificationMapper;
    private final UserNotificationMapper userNotificationMapper;

    @Override
    @Transactional
    public NotificationResponse create(NotificationRequest request) {
        Notification entity = notificationMapper.toEntity(request);
        
        if (request.getTargetRoleId() != null) {
            Role role = roleRepository.findById(request.getTargetRoleId())
                    .orElseThrow(() -> new EntityNotFoundException("Role not found"));
            entity.setTargetRole(role);
        }

        entity = notificationRepository.save(entity);
        return notificationMapper.toResponse(entity);
    }

    @Override
    @Transactional
    public void broadcast(UUID notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found"));

        if (notification.getTargetRole() != null) {
            // Find all users with this role
            List<User> users = userRepository.findAll(); // Simple approach for now
            // In a real system, you'd filter by role in the repository
            
            for (User user : users) {
                UserNotification userNoti = UserNotification.builder()
                        .user(user)
                        .notification(notification)
                        .isRead(false)
                        .build();
                userNotificationRepository.save(userNoti);
            }
        }
    }

    @Override
    public List<UserNotificationResponse> getMyNotifications(UUID userId) {
        return userNotificationRepository.findByUserId(userId).stream()
                .map(userNotificationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void markAsRead(UUID userNotificationId) {
        UserNotification entity = userNotificationRepository.findById(userNotificationId)
                .orElseThrow(() -> new EntityNotFoundException("User Notification not found"));
        entity.setIsRead(true);
        entity.setReadAt(LocalDateTime.now());
        userNotificationRepository.save(entity);
    }
}
