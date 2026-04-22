package com.edusys.modules.academic.mapper;

import com.edusys.modules.academic.dto.request.TrainingProgramRequest;
import com.edusys.modules.academic.dto.response.TrainingProgramResponse;
import com.edusys.modules.academic.entity.TrainingProgram;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {MajorMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TrainingProgramMapper {

    @Mapping(target = "major", source = "major")
    TrainingProgramResponse toResponse(TrainingProgram entity);

    @Named("mapTrainingProgramShallow")
    @Mapping(target = "major", ignore = true)
    TrainingProgramResponse toShallowResponse(TrainingProgram entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "major", ignore = true)
    @Mapping(target = "academicYearId", ignore = true)
    TrainingProgram toEntity(TrainingProgramRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "major", ignore = true)
    @Mapping(target = "academicYearId", ignore = true)
    void updateEntity(TrainingProgramRequest request, @MappingTarget TrainingProgram entity);
}

