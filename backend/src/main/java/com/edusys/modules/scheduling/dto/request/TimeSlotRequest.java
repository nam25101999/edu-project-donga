package com.edusys.modules.scheduling.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TimeSlotRequest {

    @NotBlank(message = "Slot code is required")
    @Size(max = 50)
    private String slotCode;

    private LocalTime startTime;
    private LocalTime endTime;
    private String description;
}
