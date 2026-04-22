package com.edusys.modules.scheduling.entity;

import com.edusys.core.base.BaseEntity;
import com.edusys.modules.infrastructure.entity.Room;
import com.edusys.modules.staff.entity.Employee;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDate;

@Entity
@Table(name = "schedules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE schedules SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class Schedule extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_section_id")
    private CourseSection courseSection;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee lecturer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private Room room;

    @Column(name = "day_of_week")
    private Integer dayOfWeek; // 2-8 (Monday-Sunday)

    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "time_slot_id")
    private TimeSlot timeSlot;

    @Column(length = 50)
    private String shift; // e.g., MORNING, AFTERNOON

    @Column(name = "start_period")
    private Integer startPeriod;

    @Column(name = "end_period")
    private Integer endPeriod;

    @Column(name = "number_of_periods")
    private Integer numberOfPeriods;

    @Column(length = 100)
    private String mode; // e.g., OFFLINE, ONLINE, HYBRID

    @Column(length = 255)
    private String status;

    @Column(name = "schedule_status", length = 50)
    private String scheduleStatus; // e.g., SCHEDULED, RESCHEDULED, CANCELLED

    @Column(length = 255)
    private String note;
}
