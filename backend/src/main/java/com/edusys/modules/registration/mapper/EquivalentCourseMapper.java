package com.edusys.modules.registration.mapper;

import com.edusys.modules.academic.mapper.CourseMapper;
import com.edusys.modules.registration.dto.request.EquivalentCourseRequest;
import com.edusys.modules.registration.dto.response.EquivalentCourseResponse;
import com.edusys.modules.registration.entity.EquivalentCourse;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {CourseMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EquivalentCourseMapper {

    @Mapping(target = "originalCourse", source = "originalCourse")
    @Mapping(target = "equivalentCourse", source = "equivalentCourse")
    EquivalentCourseResponse toResponse(EquivalentCourse entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalCourse", ignore = true)
    @Mapping(target = "equivalentCourse", ignore = true)
    EquivalentCourse toEntity(EquivalentCourseRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalCourse", ignore = true)
    @Mapping(target = "equivalentCourse", ignore = true)
    void updateEntity(EquivalentCourseRequest request, @MappingTarget EquivalentCourse entity);
}

