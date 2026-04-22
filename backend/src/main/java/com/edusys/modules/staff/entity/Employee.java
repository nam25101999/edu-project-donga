package com.edusys.modules.staff.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.users.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE employees SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Employee extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user; // Relationship to Nhóm I (Users)

    @Column(name = "employee_code", nullable = false, unique = true, length = 100)
    private String employeeCode;

    @org.hibernate.annotations.Nationalized
    @Column(name = "full_name", nullable = false, length = 255)
    private String fullName;

    @Column(name = "date_of_birth")
    private java.time.LocalDate dateOfBirth;

    @Column(length = 50)
    private String gender;

    @org.hibernate.annotations.Nationalized
    @Column(length = 500)
    private String address;

    @Column(length = 255)
    private String email;

    @Column(length = 20)
    private String phone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private Department department;

    @Column(name = "hire_date")
    private java.time.LocalDate hireDate;

    @Column(name = "contract_type", length = 255)
    private String contractType;

    @Column(name = "salary_coefficient", precision = 4, scale = 2)
    private java.math.BigDecimal salaryCoefficient;

    @org.hibernate.annotations.Nationalized
    @Column(name = "academic_degree", length = 100)
    private String academicDegree;

    @org.hibernate.annotations.Nationalized
    @Column(name = "academic_title", length = 100)
    private String academicTitle;

    @Column(length = 255)
    private String specialization;

    @Column(name = "start_date")
    private java.time.LocalDateTime startDate;

    @Column(name = "end_date")
    private java.time.LocalDateTime endDate;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<EmployeePosition> employeePositions;
}
