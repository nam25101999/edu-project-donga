package com.edusys.modules.infrastructure.mapper;

import com.edusys.modules.infrastructure.dto.request.FloorRequest;
import com.edusys.modules.infrastructure.dto.response.FloorResponse;
import com.edusys.modules.infrastructure.entity.Floor;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {BuildingMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FloorMapper {

    @Mapping(target = "building", source = "building")
    FloorResponse toResponse(Floor entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "building", ignore = true)
    Floor toEntity(FloorRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "building", ignore = true)
    void updateEntity(FloorRequest request, @MappingTarget Floor entity);
}

