package com.edusys.modules.exams.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.staff.entity.Employee;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "exam_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE exam_results SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class ExamResult extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_id")
    private ExamRegistration registration;

    @Column(precision = 4, scale = 2)
    private BigDecimal score;

    @Column(length = 50)
    private String status; // Pass, Fail, Null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "graded_by")
    private Employee grader;

    @Column(name = "graded_at")
    private LocalDateTime gradedAt;

    @Column(name = "is_locked")
    @Builder.Default
    private Boolean isLocked = false;

    @Column(name = "appeal_status", length = 20)
    private String appealStatus;
}
