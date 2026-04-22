package com.edusys.modules.scheduling.mapper;

import com.edusys.modules.scheduling.dto.request.SchoolYearRequest;
import com.edusys.modules.scheduling.dto.response.SchoolYearResponse;
import com.edusys.modules.scheduling.entity.SchoolYear;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SchoolYearMapper {

    SchoolYearResponse toResponse(SchoolYear entity);

    @Mapping(target = "id", ignore = true)
    SchoolYear toEntity(SchoolYearRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(SchoolYearRequest request, @MappingTarget SchoolYear entity);
}
