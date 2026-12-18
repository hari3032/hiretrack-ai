package com.hari.hiretrack.dto;

import java.util.List;
import java.util.Map;

public class DashboardDto {
    public record DashboardResponse(long totalApplications, Map<String, Long> byStage,
                                    double interviewConversionRate, double averageMatchScore,
                                    long upcomingWalkIns, Map<String, Long> weeklyTrend,
                                    List<String> recentActivity) {}
    public record ReportResponse(Map<String, Long> funnel, Map<String, Long> byLocation,
                                 Map<String, Long> byRole, double averageMatchScore,
                                 long totalJobs, long totalApplications) {}
    public record SearchResult(String type, Long id, String title, String subtitle) {}
    public record PageResponse<T>(List<T> content, long totalElements, int totalPages, int page, int size) {}
}

