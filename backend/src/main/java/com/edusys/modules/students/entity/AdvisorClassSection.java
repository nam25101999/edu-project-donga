package com.edusys.modules.students.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "advisor_classe_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE advisor_classe_sections SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class AdvisorClassSection extends BaseEntity {

    @Column(name = "employee_id", nullable = false)
    private UUID employeeId; // Relationship to Nhóm III (Employees) - The Advisor

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_classe_id", nullable = false)
    private StudentClass studentClass;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;
}
