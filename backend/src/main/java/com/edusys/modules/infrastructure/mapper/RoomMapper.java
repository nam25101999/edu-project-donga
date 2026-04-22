package com.edusys.modules.infrastructure.mapper;

import com.edusys.modules.infrastructure.dto.request.RoomRequest;
import com.edusys.modules.infrastructure.dto.response.RoomResponse;
import com.edusys.modules.infrastructure.entity.Room;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {BuildingMapper.class, FloorMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoomMapper {

    @Mapping(target = "building", source = "building")
    @Mapping(target = "floor", source = "floor")
    RoomResponse toResponse(Room entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "building", ignore = true)
    @Mapping(target = "floor", ignore = true)
    Room toEntity(RoomRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "building", ignore = true)
    @Mapping(target = "floor", ignore = true)
    void updateEntity(RoomRequest request, @MappingTarget Room entity);
}

