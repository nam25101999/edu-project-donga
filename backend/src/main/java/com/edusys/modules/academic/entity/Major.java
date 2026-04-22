package com.edusys.modules.academic.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.staff.entity.Department;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Entity
@Table(name = "majors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE majors SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Major extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @org.hibernate.annotations.Nationalized
    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "name_en", length = 255)
    private String nameEn;

    @org.hibernate.annotations.Nationalized
    @Column(length = 500)
    private String description;

    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("majors")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @NotFound(action = NotFoundAction.IGNORE)
    private Department department;

    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("major")
    @OneToMany(mappedBy = "major", fetch = FetchType.LAZY)
    private java.util.List<com.edusys.modules.students.entity.StudentClass> classes;
}
