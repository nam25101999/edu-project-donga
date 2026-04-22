package com.edusys.modules.tuition.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class TuitionFeeRequest {

    @NotNull(message = "Program ID is required")
    private UUID programId;

    @NotBlank(message = "Course year is required")
    private String courseYear;

    @NotNull(message = "Price per credit is required")
    private BigDecimal pricePerCredit;

    @NotNull(message = "Base tuition is required")
    private BigDecimal baseTuition;

    private LocalDate effectiveDate;
}
