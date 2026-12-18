package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.SkillMatchDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Resume skill-match engine using Java Collections + Streams.
 * Normalises aliases (e.g. "ReactJS" -> "react.js", "Core Java" -> "java")
 * so fresher resumes match job descriptions written in different styles.
 */
@Service
public class SkillMatchService {

    private static final Map<String, String> ALIASES = Map.ofEntries(
            Map.entry("core java", "java"), Map.entry("advanced java", "java"),
            Map.entry("reactjs", "react.js"), Map.entry("react", "react.js"),
            Map.entry("js", "javascript"), Map.entry("springboot", "spring boot"),
            Map.entry("rest api", "rest apis"), Map.entry("restful", "rest apis"),
            Map.entry("selenium webdriver", "selenium"), Map.entry("manual testing", "manual testing"),
            Map.entry("automation testing", "selenium"), Map.entry("sql", "mysql"),
            Map.entry("html5", "html"), Map.entry("css3", "css"));

    private static final Map<String, String> LEARNING_TIPS = Map.ofEntries(
            Map.entry("spring boot", "Build one REST API project with Spring Boot + MySQL and test it in Postman."),
            Map.entry("selenium", "Automate a login + search flow with Selenium WebDriver, TestNG and Page Object Model."),
            Map.entry("react.js", "Build a small React CRUD screen with forms, filters and API calls."),
            Map.entry("hibernate", "Map 3 entities with Hibernate/JPA relationships and write JPQL queries."),
            Map.entry("rest assured", "Write REST Assured tests for GET/POST APIs with status and JSON assertions."),
            Map.entry("spring ai", "Add a Spring AI ChatClient chatbot endpoint with a fallback response."),
            Map.entry("testng", "Use TestNG annotations, DataProvider and testng.xml suites in your automation project."),
            Map.entry("mysql", "Practise joins, group by and subqueries on a sample HR database."));

    public SkillMatchDto.MatchResponse match(String candidateSkills, String jobSkills) {
        Set<String> candidate = normalise(candidateSkills);
        Set<String> job = normalise(jobSkills);
        if (job.isEmpty()) {
            return new SkillMatchDto.MatchResponse(0, List.of(), List.of(),
                    List.of("Add the job's required skills to compute a match score."));
        }
        List<String> matched = job.stream().filter(candidate::contains).sorted().toList();
        List<String> missing = job.stream().filter(s -> !candidate.contains(s)).sorted().toList();
        int percent = (int) Math.round(matched.size() * 100.0 / job.size());
        List<String> suggestions = new ArrayList<>();
        for (String skill : missing) {
            suggestions.add(LEARNING_TIPS.getOrDefault(skill,
                    "Learn " + skill + " basics and add one small project/feature using it to your resume."));
        }
        if (missing.isEmpty()) {
            suggestions.add("Strong match - prepare project explanation and mock tests for this role.");
        }
        return new SkillMatchDto.MatchResponse(percent, matched, missing, suggestions);
    }

    public Set<String> normalise(String skills) {
        if (skills == null || skills.isBlank()) return Set.of();
        return java.util.Arrays.stream(skills.split("[,;/|]"))
                .map(s -> s.trim().toLowerCase(Locale.ROOT))
                .filter(s -> !s.isBlank())
                .map(s -> ALIASES.getOrDefault(s, s))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }
}

