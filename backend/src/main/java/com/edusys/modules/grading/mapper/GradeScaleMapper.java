package com.edusys.modules.grading.mapper;

import com.edusys.modules.grading.dto.request.GradeScaleRequest;
import com.edusys.modules.grading.dto.response.GradeScaleResponse;
import com.edusys.modules.grading.entity.GradeScale;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GradeScaleMapper {

    GradeScaleResponse toResponse(GradeScale entity);

    @Mapping(target = "id", ignore = true)
    GradeScale toEntity(GradeScaleRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(GradeScaleRequest request, @MappingTarget GradeScale entity);
}


