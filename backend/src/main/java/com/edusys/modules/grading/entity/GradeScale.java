package com.edusys.modules.grading.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Entity
@Table(name = "grade_scales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE grade_scales SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class GradeScale extends BaseEntity {

    @Column(name = "scale_code", nullable = false, length = 10)
    private String scaleCode; // e.g., 4.0, 10.0

    @Column(name = "min_score")
    private BigDecimal minScore;

    @Column(name = "max_score")
    private BigDecimal maxScore;

    @Column(name = "letter_grade", length = 2)
    private String letterGrade; // e.g., A, B+, C

    @Column(name = "gpa_value")
    private BigDecimal gpaValue; // e.g., 4.0, 3.5

    @Column(name = "is_pass")
    @Builder.Default
    private Boolean isPass = false;
}
