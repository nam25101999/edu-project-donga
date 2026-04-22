package com.edusys.modules.staff.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name = "departments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE departments SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Department extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @org.hibernate.annotations.Nationalized
    @Column(nullable = false, length = 255)
    private String name;

    @org.hibernate.annotations.Nationalized
    @Column(length = 500)
    private String description;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(length = 255)
    private String email;

    @org.hibernate.annotations.Nationalized
    @Column(length = 500)
    private String location;

    @Column(name = "established_date")
    private java.time.LocalDate establishedDate;

    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("department")
    @jakarta.persistence.OneToMany(mappedBy = "department", fetch = jakarta.persistence.FetchType.LAZY)
    private java.util.List<com.edusys.modules.academic.entity.Major> majors;
}
