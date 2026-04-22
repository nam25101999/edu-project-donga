package com.edusys.modules.tuition.mapper;

import com.edusys.modules.staff.mapper.EmployeeMapper;
import com.edusys.modules.tuition.dto.request.PaymentRequest;
import com.edusys.modules.tuition.dto.response.PaymentResponse;
import com.edusys.modules.tuition.entity.Payment;
import org.mapstruct.*;

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true), componentModel = "spring", uses = {StudentTuitionMapper.class, EmployeeMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PaymentMapper {

    @Mapping(target = "studentTuition", source = "studentTuition")
    @Mapping(target = "cashier", source = "cashier")
    PaymentResponse toResponse(Payment entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "studentTuition", ignore = true)
    @Mapping(target = "cashier", ignore = true)
    Payment toEntity(PaymentRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "studentTuition", ignore = true)
    @Mapping(target = "cashier", ignore = true)
    void updateEntity(PaymentRequest request, @MappingTarget Payment entity);
}

