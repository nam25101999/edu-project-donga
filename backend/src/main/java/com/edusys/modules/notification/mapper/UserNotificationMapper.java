package com.edusys.modules.notification.mapper;

import com.edusys.modules.notification.dto.UserNotificationResponse;
import com.edusys.modules.notification.entity.UserNotification;
import com.edusys.modules.users.mapper.UserMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {UserMapper.class, NotificationMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserNotificationMapper {

    @Mapping(target = "user", source = "user")
    @Mapping(target = "notification", source = "notification")
    UserNotificationResponse toResponse(UserNotification entity);
}

