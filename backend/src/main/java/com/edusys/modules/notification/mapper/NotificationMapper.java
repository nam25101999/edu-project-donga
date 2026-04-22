package com.edusys.modules.notification.mapper;

import com.edusys.modules.notification.dto.NotificationRequest;
import com.edusys.modules.notification.dto.NotificationResponse;
import com.edusys.modules.notification.entity.Notification;
import com.edusys.modules.users.mapper.RoleMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {RoleMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NotificationMapper {

    @Mapping(target = "targetRole", source = "targetRole")
    NotificationResponse toResponse(Notification entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "targetRole", ignore = true)
    Notification toEntity(NotificationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "targetRole", ignore = true)
    void updateEntity(NotificationRequest request, @MappingTarget Notification entity);
}

