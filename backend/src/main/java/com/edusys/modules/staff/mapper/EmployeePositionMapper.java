package com.edusys.modules.staff.mapper;

import com.edusys.modules.staff.dto.response.EmployeePositionResponse;
import com.edusys.modules.staff.entity.EmployeePosition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", uses = {PositionMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeePositionMapper {

    @Mapping(target = "position", source = "position")
    EmployeePositionResponse toResponse(EmployeePosition entity);
}
