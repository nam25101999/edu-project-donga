package com.edusys.modules.registration.mapper;

import com.edusys.modules.registration.dto.request.RegistrationPeriodRequest;
import com.edusys.modules.registration.dto.response.RegistrationPeriodResponse;
import com.edusys.modules.registration.entity.RegistrationPeriod;
import com.edusys.modules.scheduling.mapper.SemesterMapper;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {SemesterMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RegistrationPeriodMapper {

    @Mapping(target = "semester", source = "semester")
    RegistrationPeriodResponse toResponse(RegistrationPeriod entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "semester", ignore = true)
    RegistrationPeriod toEntity(RegistrationPeriodRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "semester", ignore = true)
    void updateEntity(RegistrationPeriodRequest request, @MappingTarget RegistrationPeriod entity);
}

