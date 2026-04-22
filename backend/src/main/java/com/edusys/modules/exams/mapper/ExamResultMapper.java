package com.edusys.modules.exams.mapper;

import com.edusys.modules.exams.dto.request.ExamResultRequest;
import com.edusys.modules.exams.dto.response.ExamResultResponse;
import com.edusys.modules.exams.entity.ExamResult;
import com.edusys.modules.staff.mapper.EmployeeMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {ExamRegistrationMapper.class, EmployeeMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamResultMapper {

    @Mapping(target = "registration", source = "registration")
    @Mapping(target = "grader", source = "grader")
    ExamResultResponse toResponse(ExamResult entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "registration", ignore = true)
    @Mapping(target = "grader", ignore = true)
    ExamResult toEntity(ExamResultRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "registration", ignore = true)
    @Mapping(target = "grader", ignore = true)
    void updateEntity(ExamResultRequest request, @MappingTarget ExamResult entity);
}

