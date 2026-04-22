package com.edusys.modules.grading.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.scheduling.entity.CourseSection;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Entity
@Table(name = "grade_components")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE grade_components SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class GradeComponent extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_class_id")
    private CourseSection courseSection;

    @Column(name = "component_code", nullable = false, length = 20)
    private String componentCode; // e.g., ATT, MID, FIN

    @Column(name = "component_name", length = 50)
    private String componentName; // e.g., Attendance, Mid-term, Final-term

    @Column(name = "weight_percentage")
    private BigDecimal weightPercentage; // e.g., 0.1, 0.3, 0.6

    @Column(name = "min_score")
    private BigDecimal minScore;

    @Column(name = "max_score")
    private BigDecimal maxScore;

    @Column(name = "is_required")
    @Builder.Default
    private Boolean isRequired = false;

    @Column(name = "input_order")
    private Integer inputOrder;
}
