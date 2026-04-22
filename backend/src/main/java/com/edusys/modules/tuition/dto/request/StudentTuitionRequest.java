package com.edusys.modules.tuition.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentTuitionRequest {

    private UUID studentId;
    private UUID semesterId;
    private UUID tuitionFeeId;
    
    private BigDecimal scholarshipDeduction;
    private BigDecimal exemptionAmount;
    
    private Integer status;
    private LocalDate deadline;
}
