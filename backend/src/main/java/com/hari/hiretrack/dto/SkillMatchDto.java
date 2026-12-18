package com.hari.hiretrack.dto;

import java.util.List;

public class SkillMatchDto {
    public record MatchRequest(String candidateSkills, String jobSkills) {}
    public record MatchResponse(int matchPercent, List<String> matchedSkills,
                                List<String> missingSkills, List<String> suggestions) {}
}

