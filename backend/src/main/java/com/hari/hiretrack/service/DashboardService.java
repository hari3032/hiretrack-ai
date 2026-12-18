package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.entity.Job;
import com.hari.hiretrack.entity.JobApplication;
import com.hari.hiretrack.entity.Stage;
import com.hari.hiretrack.entity.WalkInDrive;
import com.hari.hiretrack.repository.JobApplicationRepository;
import com.hari.hiretrack.repository.JobRepository;
import com.hari.hiretrack.repository.WalkInDriveRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

/** Dashboard + reports aggregation using Java Streams and repository queries. */
@Service
public class DashboardService {
    private final JobRepository jobs;
    private final JobApplicationRepository applications;
    private final WalkInDriveRepository drives;
    private final AuditService audit;

    public DashboardService(JobRepository jobs, JobApplicationRepository applications,
                            WalkInDriveRepository drives, AuditService audit) {
        this.jobs = jobs; this.applications = applications; this.drives = drives; this.audit = audit;
    }

    public DashboardDto.DashboardResponse dashboard(String email) {
        List<JobApplication> mine = applications.findByCandidateEmailOrderByUpdatedAtDesc(email);
        Map<String, Long> byStage = new LinkedHashMap<>();
        for (Stage s : Stage.values()) byStage.put(s.name(), 0L);
        mine.forEach(a -> byStage.merge(a.getStage().name(), 1L, Long::sum));

        long applied = mine.stream().filter(a -> a.getStage() != Stage.SAVED).count();
        long interviews = mine.stream()
                .filter(a -> a.getStage() == Stage.TECHNICAL || a.getStage() == Stage.HR
                        || a.getStage() == Stage.OFFER).count();
        double conversion = applied == 0 ? 0 : Math.round(interviews * 1000.0 / applied) / 10.0;
        double avgMatch = mine.stream().filter(a -> a.getMatchScore() != null)
                .mapToInt(JobApplication::getMatchScore).average().orElse(0);

        Map<String, Long> weekly = new LinkedHashMap<>();
        for (int i = 6; i >= 0; i--) {
            LocalDate day = LocalDate.now().minusDays(i);
            long count = mine.stream()
                    .filter(a -> a.getAppliedDate() != null && a.getAppliedDate().equals(day)).count();
            weekly.put(day.getDayOfWeek().name().substring(0, 3), count);
        }
        long upcoming = drives.findByDriveDateGreaterThanEqualOrderByDriveDateAsc(LocalDate.now()).size();
        return new DashboardDto.DashboardResponse(mine.size(), byStage, conversion,
                Math.round(avgMatch * 10.0) / 10.0, upcoming, weekly, audit.recentActivity());
    }

    public DashboardDto.ReportResponse reports(String email) {
        List<JobApplication> mine = applications.findByCandidateEmailOrderByUpdatedAtDesc(email);
        Map<String, Long> funnel = new LinkedHashMap<>();
        for (Stage s : Stage.values()) {
            funnel.put(s.name(), mine.stream().filter(a -> a.getStage() == s).count());
        }
        Map<Long, Job> jobById = jobs.findAll().stream().collect(Collectors.toMap(Job::getId, j -> j));
        Map<String, Long> byLocation = mine.stream()
                .filter(a -> jobById.containsKey(a.getJobId()))
                .collect(Collectors.groupingBy(a -> jobById.get(a.getJobId()).getLocation(),
                        LinkedHashMap::new, Collectors.counting()));
        Map<String, Long> byRole = mine.stream()
                .filter(a -> jobById.containsKey(a.getJobId()))
                .collect(Collectors.groupingBy(a -> jobById.get(a.getJobId()).getTitle(),
                        LinkedHashMap::new, Collectors.counting()));
        double avgMatch = mine.stream().filter(a -> a.getMatchScore() != null)
                .mapToInt(JobApplication::getMatchScore).average().orElse(0);
        return new DashboardDto.ReportResponse(funnel, byLocation, byRole,
                Math.round(avgMatch * 10.0) / 10.0, jobs.count(), mine.size());
    }

    public List<DashboardDto.SearchResult> globalSearch(String q) {
        String query = q == null ? "" : q.toLowerCase(Locale.ROOT);
        List<DashboardDto.SearchResult> results = new ArrayList<>();
        jobs.findAll().stream()
                .filter(j -> (j.getCompany() + " " + j.getTitle() + " " + j.getLocation()
                        + " " + j.getSkillsRequired()).toLowerCase(Locale.ROOT).contains(query))
                .limit(10)
                .forEach(j -> results.add(new DashboardDto.SearchResult("Job", j.getId(),
                        j.getTitle() + " at " + j.getCompany(), j.getLocation())));
        drives.findAll().stream()
                .filter(d -> (d.getCompany() + " " + d.getRole() + " " + d.getCity())
                        .toLowerCase(Locale.ROOT).contains(query))
                .limit(10)
                .forEach(d -> results.add(new DashboardDto.SearchResult("Walk-in", d.getId(),
                        d.getRole() + " at " + d.getCompany(), d.getCity() + " " + d.getDriveDate())));
        return results;
    }
}

