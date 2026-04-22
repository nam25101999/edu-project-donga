package com.edusys.modules.scheduling.mapper;

import com.edusys.modules.infrastructure.mapper.RoomMapper;
import com.edusys.modules.scheduling.dto.request.ScheduleRequest;
import com.edusys.modules.scheduling.dto.response.ScheduleResponse;
import com.edusys.modules.scheduling.entity.Schedule;
import com.edusys.modules.staff.mapper.EmployeeMapper;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), uses = {CourseSectionMapper.class, EmployeeMapper.class, RoomMapper.class, TimeSlotMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ScheduleMapper {

    @Mapping(target = "courseSection", source = "courseSection")
    @Mapping(target = "lecturer", source = "lecturer")
    @Mapping(target = "room", source = "room")
    @Mapping(target = "timeSlot", source = "timeSlot")
    ScheduleResponse toResponse(Schedule entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    @Mapping(target = "lecturer", ignore = true)
    @Mapping(target = "room", ignore = true)
    @Mapping(target = "timeSlot", ignore = true)
    Schedule toEntity(ScheduleRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courseSection", ignore = true)
    @Mapping(target = "lecturer", ignore = true)
    @Mapping(target = "room", ignore = true)
    @Mapping(target = "timeSlot", ignore = true)
    void updateEntity(ScheduleRequest request, @MappingTarget Schedule entity);
}
