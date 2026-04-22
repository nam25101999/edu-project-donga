package com.edusys.modules.tuition.dto.response;

import com.edusys.modules.staff.dto.response.EmployeeResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private UUID id;
    private StudentTuitionResponse studentTuition;
    private BigDecimal amountPaid;
    private LocalDateTime paymentDate;
    private Integer paymentMethod;
    private String paymentStatus;
    private String transactionRef;
    private EmployeeResponse cashier;
    private String notes;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
