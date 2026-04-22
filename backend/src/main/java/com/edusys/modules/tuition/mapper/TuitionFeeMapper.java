package com.edusys.modules.tuition.mapper;

import com.edusys.modules.academic.mapper.MajorMapper;
import com.edusys.modules.tuition.dto.request.TuitionFeeRequest;
import com.edusys.modules.tuition.dto.response.TuitionFeeResponse;
import com.edusys.modules.tuition.entity.TuitionFee;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {MajorMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TuitionFeeMapper {

    @Mapping(target = "program", source = "program")
    TuitionFeeResponse toResponse(TuitionFee entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "program", ignore = true)
    TuitionFee toEntity(TuitionFeeRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "program", ignore = true)
    void updateEntity(TuitionFeeRequest request, @MappingTarget TuitionFee entity);
}

