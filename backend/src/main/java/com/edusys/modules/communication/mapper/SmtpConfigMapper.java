package com.edusys.modules.communication.mapper;

import com.edusys.modules.communication.dto.SmtpConfigRequest;
import com.edusys.modules.communication.dto.SmtpConfigResponse;
import com.edusys.modules.communication.entity.SmtpConfig;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SmtpConfigMapper {

    SmtpConfigResponse toResponse(SmtpConfig entity);

    @Mapping(target = "id", ignore = true)
    SmtpConfig toEntity(SmtpConfigRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(SmtpConfigRequest request, @MappingTarget SmtpConfig entity);
}
