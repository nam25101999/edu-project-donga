package com.edusys.modules.exams.mapper;

import com.edusys.modules.exams.dto.response.ExamTypeResponse;
import com.edusys.modules.exams.entity.ExamType;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamTypeMapper {
    ExamTypeResponse toResponse(ExamType entity);
}
