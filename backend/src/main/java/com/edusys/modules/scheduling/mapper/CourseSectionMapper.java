package com.edusys.modules.scheduling.mapper;

import com.edusys.modules.academic.mapper.CourseMapper;
import com.edusys.modules.scheduling.dto.request.CourseSectionRequest;
import com.edusys.modules.scheduling.dto.response.CourseSectionResponse;
import com.edusys.modules.scheduling.entity.CourseSection;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {CourseMapper.class, SemesterMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseSectionMapper {

    @Mapping(target = "course", source = "course")
    @Mapping(target = "semester", source = "semester")
    CourseSectionResponse toResponse(CourseSection entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "course", ignore = true)
    @Mapping(target = "semester", ignore = true)
    CourseSection toEntity(CourseSectionRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "course", ignore = true)
    @Mapping(target = "semester", ignore = true)
    void updateEntity(CourseSectionRequest request, @MappingTarget CourseSection entity);
}

