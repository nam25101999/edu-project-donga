package com.edusys.modules.scheduling.dto.response;

import com.edusys.modules.infrastructure.dto.response.RoomResponse;
import com.edusys.modules.staff.dto.response.EmployeeResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleResponse {
    private UUID id;
    private CourseSectionResponse courseSection;
    private EmployeeResponse lecturer;
    private RoomResponse room;
    private TimeSlotResponse timeSlot;
    private Integer dayOfWeek;
    private LocalDate date;
    private String shift;
    private Integer startPeriod;
    private Integer endPeriod;
    private Integer numberOfPeriods;
    private String mode;
    private String status;
    private String scheduleStatus;
    private String note;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
