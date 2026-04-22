package com.edusys.modules.exams.mapper;

import com.edusys.modules.exams.dto.request.ExamPaperRequest;
import com.edusys.modules.exams.dto.response.ExamPaperResponse;
import com.edusys.modules.exams.entity.ExamPaper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {ExamMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamPaperMapper {

    @Mapping(target = "exam", source = "exam")
    ExamPaperResponse toResponse(ExamPaper entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "exam", ignore = true)
    ExamPaper toEntity(ExamPaperRequest request);
}

