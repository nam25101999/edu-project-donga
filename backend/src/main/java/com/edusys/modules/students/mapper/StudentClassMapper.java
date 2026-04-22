package com.edusys.modules.students.mapper;

import com.edusys.modules.students.dto.request.StudentClassRequest;
import com.edusys.modules.students.dto.response.StudentClassResponse;
import com.edusys.modules.students.entity.StudentClass;
import org.mapstruct.*;

@Mapper(
    componentModel = "spring", 
    builder = @org.mapstruct.Builder(disableBuilder = true), 
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    uses = {
        com.edusys.modules.staff.mapper.EmployeeMapper.class,
        com.edusys.modules.academic.mapper.MajorMapper.class,
        com.edusys.modules.academic.mapper.TrainingProgramMapper.class
    }
)
public interface StudentClassMapper {

    @Mapping(target = "department", ignore = true)
    @Mapping(target = "major", source = "major", qualifiedByName = "mapMajorShallow")
    @Mapping(target = "trainingProgram", source = "trainingProgram", qualifiedByName = "mapTrainingProgramShallow")
    @Mapping(target = "advisor", source = "advisor", qualifiedByName = "mapEmployeeWithoutDepartment")
    StudentClassResponse toResponse(StudentClass entity);

    @Mapping(target = "id", ignore = true)
    StudentClass toEntity(StudentClassRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntity(StudentClassRequest request, @MappingTarget StudentClass entity);
}
