package com.edusys.modules.infrastructure.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE rooms SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Room extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code; // e.g., A101, B202

    @Column(length = 255)
    private String name; // e.g., Phòng học 101

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private Building building;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "floor_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private Floor floor;

    private Integer capacity;

    @Column(length = 50)
    private String type; // e.g., Lecture Hall, Laboratory

    @Column(length = 50)
    private String status; // e.g., AVAILABLE, UNDER_MAINTENANCE

    @Column(name = "has_projector")
    @Builder.Default
    private Boolean hasProjector = false;

    @Column(name = "has_air_conditioner")
    @Builder.Default
    private Boolean hasAirConditioner = false;

    @Column(name = "has_computer")
    @Builder.Default
    private Boolean hasComputer = false;

    @Column(length = 255)
    private String description;
}
