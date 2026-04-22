package com.edusys.modules.system.mapper;

import com.edusys.modules.system.dto.SystemSettingRequest;
import com.edusys.modules.system.dto.SystemSettingResponse;
import com.edusys.modules.system.entity.SystemSetting;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SystemSettingMapper {

    SystemSettingResponse toResponse(SystemSetting entity);

    @Mapping(target = "id", ignore = true)
    SystemSetting toEntity(SystemSettingRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(SystemSettingRequest request, @MappingTarget SystemSetting entity);
}
