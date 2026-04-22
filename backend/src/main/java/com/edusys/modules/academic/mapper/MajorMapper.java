package com.edusys.modules.academic.mapper;

import com.edusys.modules.academic.dto.request.MajorRequest;
import com.edusys.modules.academic.dto.response.MajorResponse;
import com.edusys.modules.academic.entity.Major;
import com.edusys.modules.staff.mapper.DepartmentMapper;
import org.mapstruct.*;

@Mapper(
    builder = @org.mapstruct.Builder(disableBuilder = true),
    componentModel = "spring",
    uses = {
        com.edusys.modules.staff.mapper.DepartmentMapper.class,
        com.edusys.modules.students.mapper.StudentClassMapper.class
    },
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface MajorMapper {

    @Mapping(target = "department", source = "department", qualifiedByName = "mapDepartmentWithoutMajors")
    MajorResponse toResponse(Major entity);

    @Named("mapMajorShallow")
    @Mapping(target = "classes", ignore = true)
    @Mapping(target = "department", ignore = true)
    MajorResponse toShallowResponse(Major entity);

    @Named("mapDepartmentWithoutMajors")
    @Mapping(target = "majors", ignore = true)
    com.edusys.modules.staff.dto.response.DepartmentResponse toDepartmentResponse(com.edusys.modules.staff.entity.Department department);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    Major toEntity(MajorRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    void updateEntity(MajorRequest request, @MappingTarget Major entity);
}

