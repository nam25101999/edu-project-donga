package com.edusys.modules.communication.mapper;

import com.edusys.modules.communication.dto.EmailQueueRequest;
import com.edusys.modules.communication.dto.EmailQueueResponse;
import com.edusys.modules.communication.entity.EmailQueue;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {EmailTemplateMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmailQueueMapper {

    @Mapping(target = "template", source = "template")
    EmailQueueResponse toResponse(EmailQueue entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "template", ignore = true)
    EmailQueue toEntity(EmailQueueRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "template", ignore = true)
    void updateEntity(EmailQueueRequest request, @MappingTarget EmailQueue entity);
}

