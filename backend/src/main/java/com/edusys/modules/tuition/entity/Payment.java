package com.edusys.modules.tuition.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.staff.entity.Employee;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE payments SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Payment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tuition_id")
    private StudentTuition studentTuition;

    @Column(name = "amount_paid", precision = 15, scale = 2)
    private BigDecimal amountPaid;

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    @Column(name = "payment_method")
    private Integer paymentMethod; // e.g., 1: CASH, 2: BANK_TRANSFER, 3: ONLINE

    @Column(name = "payment_status", length = 20)
    private String paymentStatus; // e.g., COMPLETED, PENDING, FAILED

    @Column(name = "transaction_ref", length = 100)
    private String transactionRef;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cashier_id")
    private Employee cashier;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String notes;
}
