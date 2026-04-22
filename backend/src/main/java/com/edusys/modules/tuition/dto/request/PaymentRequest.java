package com.edusys.modules.tuition.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @NotNull(message = "Tuition ID is required")
    private UUID studentTuitionId;

    @NotNull(message = "Amount paid is required")
    private BigDecimal amountPaid;

    private Integer paymentMethod;
    private String paymentStatus;
    private String transactionRef;
    private UUID cashierId;
    private String notes;
}
