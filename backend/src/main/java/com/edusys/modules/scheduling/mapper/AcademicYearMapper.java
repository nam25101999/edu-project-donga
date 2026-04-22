package com.edusys.modules.scheduling.mapper;

import com.edusys.modules.scheduling.dto.request.AcademicYearRequest;
import com.edusys.modules.scheduling.dto.response.AcademicYearResponse;
import com.edusys.modules.scheduling.entity.AcademicYear;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AcademicYearMapper {

    AcademicYearResponse toResponse(AcademicYear entity);

    @Mapping(target = "id", ignore = true)
    AcademicYear toEntity(AcademicYearRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(AcademicYearRequest request, @MappingTarget AcademicYear entity);
}
