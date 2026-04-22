package com.edusys.modules.infrastructure.mapper;

import com.edusys.modules.infrastructure.dto.request.BuildingRequest;
import com.edusys.modules.infrastructure.dto.response.BuildingResponse;
import com.edusys.modules.infrastructure.entity.Building;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BuildingMapper {

    BuildingResponse toResponse(Building entity);

    @Mapping(target = "id", ignore = true)
    Building toEntity(BuildingRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(BuildingRequest request, @MappingTarget Building entity);
}
