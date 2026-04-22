package com.edusys.modules.tuition.mapper;

import com.edusys.modules.scheduling.mapper.SemesterMapper;
import com.edusys.modules.students.mapper.StudentMapper;
import com.edusys.modules.tuition.dto.request.StudentTuitionRequest;
import com.edusys.modules.tuition.dto.response.StudentTuitionResponse;
import com.edusys.modules.tuition.entity.StudentTuition;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {StudentMapper.class, SemesterMapper.class, TuitionFeeMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StudentTuitionMapper {

    @Mapping(target = "student", source = "student")
    @Mapping(target = "semester", source = "semester")
    @Mapping(target = "tuitionFee", source = "tuitionFee")
    StudentTuitionResponse toResponse(StudentTuition entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "semester", ignore = true)
    @Mapping(target = "tuitionFee", ignore = true)
    StudentTuition toEntity(StudentTuitionRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "semester", ignore = true)
    @Mapping(target = "tuitionFee", ignore = true)
    void updateEntity(StudentTuitionRequest request, @MappingTarget StudentTuition entity);
}

