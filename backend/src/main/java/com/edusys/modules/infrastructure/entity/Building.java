package com.edusys.modules.infrastructure.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name = "buildings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE buildings SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Building extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code; // e.g., A, B, C

    @Column(length = 255)
    private String name; // e.g., Toà nhà A

    @Column(length = 200)
    private String address;

    @Column(name = "total_floors")
    private Integer totalFloors;

    @Column(name = "building_type", length = 10)
    private String buildingType;

    @Column(length = 255)
    private String description;

    @Column(length = 255)
    private String note;
}
