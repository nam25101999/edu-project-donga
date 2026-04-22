package com.edusys.modules.students.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.users.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE students SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Student extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = false)
    private User user; // Relationship to Nhóm I (Users)

    @Column(nullable = false, unique = true, length = 100)
    private String code; // MSSV

    @org.hibernate.annotations.Nationalized
    @Column(name = "full_name", nullable = false, length = 255)
    private String fullName;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(length = 10)
    private String gender; // 1: Nam, 2: Nữ, 0: Khác

    @Column(name = "personal_identification_number", length = 20)
    private String identificationNumber; // CMND/CCCD

    @Column(name = "date_of_issue")
    private LocalDate dateOfIssue;

    @org.hibernate.annotations.Nationalized
    @Column(name = "card_place", length = 100)
    private String cardPlace;

    @org.hibernate.annotations.Nationalized
    @Column(length = 300)
    private String address;

    @org.hibernate.annotations.Nationalized
    @Column(name = "current_address", length = 300)
    private String currentAddress;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "academic_year_id")
    private com.edusys.modules.scheduling.entity.AcademicYear academicYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private com.edusys.modules.staff.entity.Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "major_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private com.edusys.modules.academic.entity.Major major;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_program_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private com.edusys.modules.academic.entity.TrainingProgram trainingProgram;

    @Column(name = "cohort", length = 20)
    private String cohort; // e.g., K22, K23

    @Column(length = 50)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_classe_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private StudentClass studentClass;

    @Column(name = "admission_year")
    private LocalDateTime admissionYear;
}
