package com.edusys.modules.infrastructure.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name = "floors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE floors SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Floor extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code; // e.g., A_F1, B_F2

    @Column(length = 255)
    private String name; // e.g., Táº§ng 1

    @Column(name = "floor_number")
    private Integer floorNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private Building building;

    @Column(length = 255)
    private String description;
}
