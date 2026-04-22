package com.edusys.modules.graduation.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.academic.entity.TrainingProgram;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Entity
@Table(name = "graduation_conditions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE graduation_conditions SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class GraduationCondition extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id")
    private TrainingProgram trainingProgram;

    @Column(name = "applied_cohort", length = 10)
    private String appliedCohort; // e.g., K22, K23

    @Column(name = "min_total_credits")
    private Integer minTotalCredits;

    @Column(name = "min_gpa", precision = 3, scale = 2)
    private BigDecimal minGPA;

    @Column(name = "max_failed_credits")
    private Integer maxFailedCredits;

    @Column(name = "english_requirement", length = 100)
    private String englishRequirement;

    @Column(name = "it_requirement", length = 100)
    private String itRequirement;

    @Column(name = "conduct_required", length = 50)
    private String conductRequired;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String note;
}
