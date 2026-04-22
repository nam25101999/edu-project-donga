package com.edusys.modules.scheduling.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleRequest {

    private UUID courseSectionId;
    private UUID lecturerId;
    private UUID roomId;
    private UUID timeSlotId;
    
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
}
