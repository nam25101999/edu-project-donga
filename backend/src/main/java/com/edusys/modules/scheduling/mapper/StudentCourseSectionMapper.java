package com.edusys.modules.scheduling.mapper;

import com.edusys.modules.scheduling.dto.response.StudentCourseSectionResponse;
import com.edusys.modules.scheduling.entity.StudentCourseSection;
import com.edusys.modules.students.mapper.StudentMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {StudentMapper.class, CourseSectionMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StudentCourseSectionMapper {

    @Mapping(target = "student", source = "student")
    @Mapping(target = "courseSection", source = "courseSection")
    StudentCourseSectionResponse toResponse(StudentCourseSection entity);
}

