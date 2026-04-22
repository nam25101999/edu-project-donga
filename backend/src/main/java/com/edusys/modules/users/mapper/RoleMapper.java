package com.edusys.modules.users.mapper;

import com.edusys.modules.users.dto.request.RoleRequest;
import com.edusys.modules.users.dto.response.RoleResponse;
import com.edusys.modules.users.entity.Role;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoleMapper {

    RoleResponse toResponse(Role role);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isSystem", ignore = true)
    @Mapping(target = "permissions", ignore = true)
    Role toEntity(RoleRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isSystem", ignore = true)
    @Mapping(target = "permissions", ignore = true)
    void updateEntity(RoleRequest request, @MappingTarget Role role);
}
