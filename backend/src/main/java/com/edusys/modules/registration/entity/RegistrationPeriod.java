package com.edusys.modules.registration.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.scheduling.entity.Semester;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@Entity
@Table(name = "registration_periods")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE registration_periods SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class RegistrationPeriod extends BaseEntity {

    @Column(length = 200)
    private String name; // e.g., Đợt đăng ký sớm Học kỳ 1

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "semester_id")
    private Semester semester;

    @Column(name = "start_time")
    private LocalDateTime startTime;

    @Column(name = "end_time")
    private LocalDateTime endTime;

    @Column(name = "target_config", columnDefinition = "NVARCHAR(MAX)")
    private String targetConfig; // JSON or descriptive string of who can register

    @Column(name = "max_credits")
    private Integer maxCredits;

    @Column(name = "min_credits")
    private Integer minCredits;

    @Column(name = "allow_retake")
    @Builder.Default
    private Boolean allowRetake = false;
}
