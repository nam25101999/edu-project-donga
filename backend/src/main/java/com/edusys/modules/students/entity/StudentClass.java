package com.edusys.modules.students.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "student_classes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE student_classes SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class StudentClass extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @org.hibernate.annotations.Nationalized
    @Column(nullable = false, length = 255)
    private String name;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "academic_year_id")
    private com.edusys.modules.scheduling.entity.AcademicYear academicYear;

    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("majors")
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "department_id")
    private com.edusys.modules.staff.entity.Department department;

    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("classes")
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "major_id")
    private com.edusys.modules.academic.entity.Major major;

    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "training_program_id")
    private com.edusys.modules.academic.entity.TrainingProgram trainingProgram;

    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"department", "user"})
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @jakarta.persistence.JoinColumn(name = "employee_id")
    private com.edusys.modules.staff.entity.Employee advisor; // advisor 
}
