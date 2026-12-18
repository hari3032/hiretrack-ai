package com.hari.hiretrack.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hari.hiretrack.dto.ChatDto;
import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.dto.SkillMatchDto;
import com.hari.hiretrack.service.AiCareerService;
import com.hari.hiretrack.service.DashboardService;
import com.hari.hiretrack.service.SkillMatchService;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AiAndDashboardController {
    private final AiCareerService ai;
    private final SkillMatchService skillMatch;
    private final DashboardService dashboard;

    public AiAndDashboardController(AiCareerService ai, SkillMatchService skillMatch,
                                    DashboardService dashboard) {
        this.ai = ai; this.skillMatch = skillMatch; this.dashboard = dashboard;
    }

    @PostMapping("/ai/chat")
    public ChatDto.ChatResponse chat(@Valid @RequestBody ChatDto.ChatRequest request) {
        return ai.chat(request);
    }

    @PostMapping("/skill-match")
    public SkillMatchDto.MatchResponse match(@RequestBody SkillMatchDto.MatchRequest request) {
        return skillMatch.match(request.candidateSkills(), request.jobSkills());
    }

    @GetMapping("/dashboard")
    public DashboardDto.DashboardResponse dashboard(HttpServletRequest http) {
        return dashboard.dashboard((String) http.getAttribute("userEmail"));
    }

    @GetMapping("/reports")
    public DashboardDto.ReportResponse reports(HttpServletRequest http) {
        return dashboard.reports((String) http.getAttribute("userEmail"));
    }

    @GetMapping("/search")
    public List<DashboardDto.SearchResult> search(@RequestParam String q) {
        return dashboard.globalSearch(q);
    }
}

