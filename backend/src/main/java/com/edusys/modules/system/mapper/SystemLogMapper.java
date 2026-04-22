package com.edusys.modules.system.mapper;

import com.edusys.modules.system.dto.SystemLogResponse;
import com.edusys.modules.system.entity.SystemLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SystemLogMapper {

    @Mapping(target = "createdBy", expression = "java(entity.getCreatedBy() != null ? entity.getCreatedBy().toString() : null)")
    SystemLogResponse toResponse(SystemLog entity);
}
