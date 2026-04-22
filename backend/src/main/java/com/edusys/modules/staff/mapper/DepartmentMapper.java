package com.edusys.modules.staff.mapper;

import com.edusys.modules.staff.dto.request.DepartmentRequest;
import com.edusys.modules.staff.dto.response.DepartmentResponse;
import com.edusys.modules.staff.entity.Department;
import org.mapstruct.*;

@Mapper(
    componentModel = "spring",
    builder = @org.mapstruct.Builder(disableBuilder = true),
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    uses = {com.edusys.modules.academic.mapper.MajorMapper.class}
)
public interface DepartmentMapper {

    DepartmentResponse toResponse(Department entity);

    @Mapping(target = "id", ignore = true)
    Department toEntity(DepartmentRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(DepartmentRequest request, @MappingTarget Department entity);
}
