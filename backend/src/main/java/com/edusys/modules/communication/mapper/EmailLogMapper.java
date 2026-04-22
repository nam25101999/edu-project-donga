package com.edusys.modules.communication.mapper;

import com.edusys.modules.communication.dto.EmailLogResponse;
import com.edusys.modules.communication.entity.EmailLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {EmailTemplateMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmailLogMapper {

    @Mapping(target = "template", source = "template")
    EmailLogResponse toResponse(EmailLog entity);
}

