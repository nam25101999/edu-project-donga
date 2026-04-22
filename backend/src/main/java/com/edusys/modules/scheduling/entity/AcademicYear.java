package com.edusys.modules.scheduling.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDate;

@Entity
@Table(name = "academic_years")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE academic_years SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class AcademicYear extends BaseEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String code; // e.g., K2023, K2024

    @Column(length = 100)
    private String name; // e.g., Khóa 2023-2027

    @Column(name = "\"year\"", length = 20)
    private String year; // e.g., 2023

    @Column(length = 255)
    private String description;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;
}
