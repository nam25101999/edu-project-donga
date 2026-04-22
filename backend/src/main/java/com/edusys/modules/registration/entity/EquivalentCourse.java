package com.edusys.modules.registration.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.academic.entity.Course;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDate;

@Entity
@Table(name = "equivalent_courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE equivalent_courses SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class EquivalentCourse extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "original_course_id")
    private Course originalCourse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equivalent_course_id")
    private Course equivalentCourse;

    @Column(name = "equivalence_type")
    private Integer equivalenceType; // e.g., 1:1, N:1

    @Column(name = "effect_date")
    private LocalDate effectDate;

    @Column(length = 500)
    private String note;
}
