package com.edusys.modules.grading.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.registration.entity.CourseRegistration;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Entity
@Table(name = "student_summaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE student_summaries SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class StudentSummary extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_id")
    private CourseRegistration registration;

    @Column(name = "total_score", precision = 4, scale = 2)
    private BigDecimal totalScore;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scale_id")
    private GradeScale gradeScale;

    @Column(name = "letter_grade", length = 2)
    private String letterGrade;

    @Column(name = "gpa_value", precision = 3, scale = 2)
    private BigDecimal gpaValue;

    @Column(length = 10)
    private String result; // e.g., PASS, FAIL

    @Column(name = "is_finalized")
    @Builder.Default
    private Boolean isFinalized = false;
}
