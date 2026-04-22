package com.edusys.modules.students.mapper;

import com.edusys.modules.students.dto.request.StudentRequest;
import com.edusys.modules.students.dto.response.StudentResponse;
import com.edusys.modules.students.entity.Student;
import com.edusys.modules.users.mapper.UserMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {UserMapper.class, StudentClassMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StudentMapper {

    @Mapping(target = "user", source = "user")
    @Mapping(target = "studentClass", source = "studentClass")
    StudentResponse toResponse(Student entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "studentClass", ignore = true)
    @Mapping(target = "admissionYear", ignore = true)
    Student toEntity(StudentRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "studentClass", ignore = true)
    @Mapping(target = "admissionYear", ignore = true)
    @Mapping(target = "code", ignore = true) // MSSV usually shouldn't change
    void updateEntity(StudentRequest request, @MappingTarget Student entity);
}

