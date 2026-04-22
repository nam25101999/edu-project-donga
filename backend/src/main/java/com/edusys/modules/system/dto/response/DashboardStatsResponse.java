package com.edusys.modules.system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsResponse {
    private Long totalStudents;
    private Long totalEmployees;
    private Long totalCourses;
    private Long totalDepartments;
    private BigDecimal totalTuitionAmount;
    private Double attendanceRate;
    private Double systemKpi;
    private List<ActivityResponse> recentActivities;
    private List<ChartPoint> trends;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChartPoint {
        private String name;
        private Long students;
        private Long staff;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ActivityResponse {
        private String id;
        private String title;
        private String description;
        private String type;
        private String time;
        private String status;
    }
}
