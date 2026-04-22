package com.edusys.modules.academic.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.util.UUID;

@Entity
@Table(name = "training_programs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE training_programs SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class TrainingProgram extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "name_en", length = 255)
    private String nameEn;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "major_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private Major major;

    @Column(name = "academic_year_id")
    private UUID academicYearId; // Relation to Nhóm V (AcademicYears)

    @Column(name = "total_credits")
    private Integer totalCredits;

    @Column(name = "duration_years")
    private Double durationYears;

    @Column(length = 50)
    private String degree; // e.g., Bachelor, Master

    @Column(length = 500)
    private String description;
}
