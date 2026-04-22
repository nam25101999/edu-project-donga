package com.edusys.modules.staff.mapper;

import com.edusys.modules.staff.dto.request.EmployeeRequest;
import com.edusys.modules.staff.dto.response.EmployeeResponse;
import com.edusys.modules.staff.entity.Employee;
import com.edusys.modules.users.mapper.UserMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {UserMapper.class, DepartmentMapper.class, PositionMapper.class, EmployeePositionMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeeMapper {

    @Mapping(target = "user", source = "user")
    @Mapping(target = "department", source = "department")
    @Mapping(target = "employeePositions", source = "employeePositions")
    EmployeeResponse toResponse(Employee entity);

    @Named("mapEmployeeWithoutDepartment")
    @Mapping(target = "department", ignore = true)
    EmployeeResponse toResponseWithoutDepartment(Employee entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "employeePositions", ignore = true)
    Employee toEntity(EmployeeRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "employeePositions", ignore = true)
    @Mapping(target = "employeeCode", ignore = true) // Usually doesn't change
    void updateEntity(EmployeeRequest request, @MappingTarget Employee entity);
}

