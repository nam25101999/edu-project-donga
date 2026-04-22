package com.edusys.modules.tuition.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.academic.entity.Major;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tuition_fees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE tuition_fees SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class TuitionFee extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id")
    private Major program; // Pricing per Major

    @Column(name = "course_year", length = 10)
    private String courseYear; // e.g., K2021, K2022

    @Column(name = "price_per_credit", precision = 15, scale = 2)
    private BigDecimal pricePerCredit;

    @Column(name = "base_tuition", precision = 15, scale = 2)
    private BigDecimal baseTuition;

    @Column(name = "effective_date")
    private LocalDate effectiveDate;
}
