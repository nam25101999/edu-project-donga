package com.edusys.modules.grading.mapper;

import com.edusys.modules.grading.dto.request.GradeComponentRequest;
import com.edusys.modules.grading.dto.response.GradeComponentResponse;
import com.edusys.modules.grading.entity.GradeComponent;
import com.edusys.modules.scheduling.mapper.CourseSectionMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {CourseSectionMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GradeComponentMapper {

    @Mapping(target = "courseSection", source = "courseSection")
    GradeComponentResponse toResponse(GradeComponent entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    GradeComponent toEntity(GradeComponentRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    void updateEntity(GradeComponentRequest request, @MappingTarget GradeComponent entity);
}

