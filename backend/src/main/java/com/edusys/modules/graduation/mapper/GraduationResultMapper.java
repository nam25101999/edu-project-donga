package com.edusys.modules.graduation.mapper;

import com.edusys.modules.graduation.dto.GraduationResultResponse;
import com.edusys.modules.graduation.entity.GraduationResult;
import com.edusys.modules.staff.mapper.EmployeeMapper;
import com.edusys.modules.students.mapper.StudentMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {StudentMapper.class, GraduationConditionMapper.class, EmployeeMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GraduationResultMapper {

    @Mapping(target = "student", source = "student")
    @Mapping(target = "graduationCondition", source = "graduationCondition")
    @Mapping(target = "reviewer", source = "reviewer")
    GraduationResultResponse toResponse(GraduationResult entity);
}

