package com.edusys.modules.students.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@Entity
@Table(name = "student_classe_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE student_classe_sections SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class StudentClassSection extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_classe_id", nullable = false)
    private StudentClass studentClass;

    @Column(length = 50)
    private String status; // studying, completed, dropped

    @Column(length = 255)
    private String note;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;
}
