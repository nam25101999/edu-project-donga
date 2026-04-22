package com.edusys.modules.academic.mapper;

import com.edusys.modules.academic.dto.request.CourseRequest;
import com.edusys.modules.academic.dto.response.CourseResponse;
import com.edusys.modules.academic.entity.Course;
import com.edusys.modules.staff.mapper.DepartmentMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {DepartmentMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CourseMapper {

    @Mapping(target = "department", source = "department")
    CourseResponse toResponse(Course entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    Course toEntity(CourseRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    void updateEntity(CourseRequest request, @MappingTarget Course entity);
}

