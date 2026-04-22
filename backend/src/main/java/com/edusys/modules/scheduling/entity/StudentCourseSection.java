package com.edusys.modules.scheduling.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.students.entity.Student;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@Entity
@Table(name = "student_course_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE student_course_sections SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class StudentCourseSection extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_section_id")
    private CourseSection courseSection;

    @Column(length = 50)
    private String status; // e.g., REGISTERED, ATTENDING, DROPPED, COMPLETED

    @Column(name = "registered_at")
    private LocalDateTime registeredAt;

    @Column(length = 255)
    private String note;
}
