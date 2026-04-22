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
@Table(name = "school_years")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE school_years SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class SchoolYear extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code; // e.g., 2025-2026

    @Column(length = 255)
    private String name; // e.g., NÄƒm há»c 2025-2026

    @Column(length = 255)
    private String description;

    @Column(length = 255)
    private String note;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;
}
