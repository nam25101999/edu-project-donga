package com.edusys.modules.staff.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@Entity
@Table(name = "employee_positions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE employee_positions SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class EmployeePosition extends BaseEntity {

    @com.fasterxml.jackson.annotation.JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "position_id")
    private Position position;

    @Column(length = 500)
    private String description;

    @Column(length = 500)
    private String note;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    // Metadata placeholders from user snippet
    @Column(name = "majors_note", length = 500)
    private String majorsNote;

    @Column(name = "training_programs_note", length = 500)
    private String trainingProgramsNote;

    @Column(name = "courses_note", length = 500)
    private String coursesNote;

    @Column(name = "training_program_courses_note", length = 500)
    private String trainingProgramCoursesNote;
}
