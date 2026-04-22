package com.edusys.modules.grading.mapper;

import com.edusys.modules.grading.dto.request.StudentComponentGradeRequest;
import com.edusys.modules.grading.dto.response.StudentComponentGradeResponse;
import com.edusys.modules.grading.entity.StudentComponentGrade;
import com.edusys.modules.registration.mapper.CourseRegistrationMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {CourseRegistrationMapper.class, GradeComponentMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StudentComponentGradeMapper {

    @Mapping(target = "registration", source = "registration")
    @Mapping(target = "gradeComponent", source = "gradeComponent")
    StudentComponentGradeResponse toResponse(StudentComponentGrade entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "registration", ignore = true)
    @Mapping(target = "gradeComponent", ignore = true)
    StudentComponentGrade toEntity(StudentComponentGradeRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "registration", ignore = true)
    @Mapping(target = "gradeComponent", ignore = true)
    void updateEntity(StudentComponentGradeRequest request, @MappingTarget StudentComponentGrade entity);
}

