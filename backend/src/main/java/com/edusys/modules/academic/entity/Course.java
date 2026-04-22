package com.edusys.modules.academic.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.staff.entity.Department;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE courses SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Course extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @Column(nullable = false, length = 255, columnDefinition = "nvarchar(255)")
    private String name;

    @Column(name = "name_en", length = 255, columnDefinition = "nvarchar(255)")
    private String nameEn;

    @Column(nullable = false)
    private Integer credits;

    @Column(name = "theory_hours")
    private Integer theoryHours;

    @Column(name = "practice_hours")
    private Integer practiceHours;

    @Column(name = "self_study_hours")
    private Integer selfStudyHours;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private Department department;

    @Column(length = 500, columnDefinition = "nvarchar(500)")
    private String description;
}
