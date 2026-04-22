package com.edusys.modules.exams.mapper;

import com.edusys.modules.scheduling.mapper.CourseSectionMapper;
import com.edusys.modules.exams.dto.request.ExamRequest;
import com.edusys.modules.exams.dto.response.ExamResponse;
import com.edusys.modules.exams.entity.Exam;
import com.edusys.modules.scheduling.mapper.SemesterMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {ExamTypeMapper.class, CourseSectionMapper.class, SemesterMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamMapper {

    @Mapping(target = "examType", source = "examType")
    @Mapping(target = "courseSection", source = "courseSection")
    @Mapping(target = "semester", source = "semester")
    ExamResponse toResponse(Exam entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "examType", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    @Mapping(target = "semester", ignore = true)
    Exam toEntity(ExamRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "examType", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    @Mapping(target = "semester", ignore = true)
    void updateEntity(ExamRequest request, @MappingTarget Exam entity);
}

