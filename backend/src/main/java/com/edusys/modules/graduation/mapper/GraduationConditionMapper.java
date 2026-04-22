package com.edusys.modules.graduation.mapper;

import com.edusys.modules.academic.mapper.TrainingProgramMapper;
import com.edusys.modules.graduation.dto.GraduationConditionRequest;
import com.edusys.modules.graduation.dto.GraduationConditionResponse;
import com.edusys.modules.graduation.entity.GraduationCondition;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {TrainingProgramMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface GraduationConditionMapper {

    @Mapping(target = "trainingProgram", source = "trainingProgram")
    GraduationConditionResponse toResponse(GraduationCondition entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trainingProgram", ignore = true)
    GraduationCondition toEntity(GraduationConditionRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trainingProgram", ignore = true)
    void updateEntity(GraduationConditionRequest request, @MappingTarget GraduationCondition entity);
}

