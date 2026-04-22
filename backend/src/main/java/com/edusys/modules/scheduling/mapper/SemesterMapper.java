package com.edusys.modules.scheduling.mapper;

import com.edusys.modules.scheduling.dto.request.SemesterRequest;
import com.edusys.modules.scheduling.dto.response.SemesterResponse;
import com.edusys.modules.scheduling.entity.Semester;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {SchoolYearMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SemesterMapper {

    @Mapping(target = "schoolYear", source = "schoolYear")
    SemesterResponse toResponse(Semester entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "schoolYear", ignore = true)
    Semester toEntity(SemesterRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "schoolYear", ignore = true)
    void updateEntity(SemesterRequest request, @MappingTarget Semester entity);
}

