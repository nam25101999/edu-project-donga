package com.edusys.modules.grading.mapper;

import com.edusys.modules.grading.dto.response.StudentSummaryResponse;
import com.edusys.modules.grading.entity.StudentSummary;
import com.edusys.modules.registration.mapper.CourseRegistrationMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {CourseRegistrationMapper.class, GradeScaleMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StudentSummaryMapper {

    @Mapping(target = "registration", source = "registration")
    @Mapping(target = "gradeScale", source = "gradeScale")
    StudentSummaryResponse toResponse(StudentSummary entity);
}

