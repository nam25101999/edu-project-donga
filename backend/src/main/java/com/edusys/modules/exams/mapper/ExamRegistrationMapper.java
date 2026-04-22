package com.edusys.modules.exams.mapper;

import com.edusys.modules.exams.dto.request.ExamRegistrationRequest;
import com.edusys.modules.exams.dto.response.ExamRegistrationResponse;
import com.edusys.modules.exams.entity.ExamRegistration;
import com.edusys.modules.students.mapper.StudentMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {ExamMapper.class, ExamRoomMapper.class, StudentMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamRegistrationMapper {

    @Mapping(target = "exam", source = "exam")
    @Mapping(target = "examRoom", source = "examRoom")
    @Mapping(target = "student", source = "student")
    ExamRegistrationResponse toResponse(ExamRegistration entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "exam", ignore = true)
    @Mapping(target = "examRoom", ignore = true)
    @Mapping(target = "student", ignore = true)
    ExamRegistration toEntity(ExamRegistrationRequest request);
}

