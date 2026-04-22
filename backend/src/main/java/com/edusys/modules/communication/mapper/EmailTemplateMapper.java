package com.edusys.modules.communication.mapper;

import com.edusys.modules.communication.dto.EmailTemplateRequest;
import com.edusys.modules.communication.dto.EmailTemplateResponse;
import com.edusys.modules.communication.entity.EmailTemplate;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmailTemplateMapper {

    EmailTemplateResponse toResponse(EmailTemplate entity);

    @Mapping(target = "id", ignore = true)
    EmailTemplate toEntity(EmailTemplateRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(EmailTemplateRequest request, @MappingTarget EmailTemplate entity);
}
