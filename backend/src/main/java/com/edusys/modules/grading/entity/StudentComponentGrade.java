package com.edusys.modules.grading.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.registration.entity.CourseRegistration;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Entity
@Table(name = "student_component_grades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE student_component_grades SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class StudentComponentGrade extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_id")
    private CourseRegistration registration;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "component_id")
    private GradeComponent gradeComponent;

    @Column(precision = 4, scale = 2)
    private BigDecimal score;

    @Column(name = "is_retake")
    @Builder.Default
    private Boolean isRetake = false;

    @Column(name = "is_locked")
    @Builder.Default
    private Boolean isLocked = false;

    @Column(length = 255)
    private String note;
}
