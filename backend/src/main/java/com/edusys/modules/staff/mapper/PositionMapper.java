package com.edusys.modules.staff.mapper;

import com.edusys.modules.staff.dto.request.PositionRequest;
import com.edusys.modules.staff.dto.response.PositionResponse;
import com.edusys.modules.staff.entity.Position;
import org.mapstruct.*;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true), uses = {DepartmentMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PositionMapper {

    PositionResponse toResponse(Position entity);

    @Mapping(target = "id", ignore = true)
    Position toEntity(PositionRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(PositionRequest request, @MappingTarget Position entity);
}
