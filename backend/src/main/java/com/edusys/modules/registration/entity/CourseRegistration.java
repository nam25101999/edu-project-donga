package com.edusys.modules.registration.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.scheduling.entity.CourseSection;
import com.edusys.modules.students.entity.Student;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@Entity
@Table(name = "course_registrations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE course_registrations SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class CourseRegistration extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_section_id")
    private CourseSection courseSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_period_id")
    private RegistrationPeriod registrationPeriod;

    @Column(name = "registration_type")
    private Integer registrationType; // e.g., NEW, RETAKE, IMPROVE

    @Column(name = "registered_at")
    private LocalDateTime registeredAt;

    private Integer status; // e.g., PENDING, SUCCESS, CANCELLED

    @Column(name = "is_paid")
    @Builder.Default
    private Boolean isPaid = false;
}
