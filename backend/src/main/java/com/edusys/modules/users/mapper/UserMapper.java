package com.edusys.modules.users.mapper;

import com.edusys.modules.users.dto.request.UserRequest;
import com.edusys.modules.users.dto.response.UserResponse;
import com.edusys.modules.users.entity.User;
import org.mapstruct.*;

@Mapper(
    builder = @org.mapstruct.Builder(disableBuilder = true),
    componentModel = "spring",
    uses = {RoleMapper.class},
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserMapper {

    UserResponse toResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true) // Handled in service
    @Mapping(target = "roles", ignore = true)    // Handled in service
    @Mapping(target = "lastLoginAt", ignore = true)
    User toEntity(UserRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "lastLoginAt", ignore = true)
    @Mapping(target = "username", ignore = true) // Username usually shouldn't change
    void updateEntity(UserRequest request, @MappingTarget User user);
}

