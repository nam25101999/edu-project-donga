package com.edusys.modules.notification.repository;

import com.edusys.modules.notification.entity.UserNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UserNotificationRepository extends JpaRepository<UserNotification, UUID> {
    List<UserNotification> findByUserId(UUID userId);
    List<UserNotification> findByUserIdAndIsRead(UUID userId, Boolean isRead);
}
