package com.edusys.modules.scheduling.mapper;

import com.edusys.modules.scheduling.dto.request.TimeSlotRequest;
import com.edusys.modules.scheduling.dto.response.TimeSlotResponse;
import com.edusys.modules.scheduling.entity.TimeSlot;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TimeSlotMapper {

    TimeSlotResponse toResponse(TimeSlot entity);

    @Mapping(target = "id", ignore = true)
    TimeSlot toEntity(TimeSlotRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(TimeSlotRequest request, @MappingTarget TimeSlot entity);
}
