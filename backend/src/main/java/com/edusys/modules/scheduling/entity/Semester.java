package com.edusys.modules.scheduling.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDate;

@Entity
@Table(name = "semesters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE semesters SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Semester extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code; // e.g., SEM1_2025

    @Column(length = 255)
    private String name; // e.g., Há»c ká»³ 1 NÄƒm há»c 2025-2026

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_year_id")
    private SchoolYear schoolYear;

    @Column(name = "school_year_name", length = 255)
    private String schoolYearName; // Cached name for quick lookup

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;
}
