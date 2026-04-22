package com.edusys.modules.exams.mapper;

import com.edusys.modules.exams.dto.request.ExamRoomRequest;
import com.edusys.modules.exams.dto.response.ExamRoomResponse;
import com.edusys.modules.exams.entity.ExamRoom;
import com.edusys.modules.infrastructure.mapper.RoomMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {ExamMapper.class, RoomMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamRoomMapper {

    @Mapping(target = "exam", source = "exam")
    @Mapping(target = "room", source = "room")
    ExamRoomResponse toResponse(ExamRoom entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "exam", ignore = true)
    @Mapping(target = "room", ignore = true)
    ExamRoom toEntity(ExamRoomRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "exam", ignore = true)
    @Mapping(target = "room", ignore = true)
    void updateEntity(ExamRoomRequest request, @MappingTarget ExamRoom entity);
}

