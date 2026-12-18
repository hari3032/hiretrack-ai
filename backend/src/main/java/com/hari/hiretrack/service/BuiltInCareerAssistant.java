package com.hari.hiretrack.service;

import java.util.Locale;

/**
 * Honest offline fallback for the AI Career Assistant. When no Spring AI
 * model key is configured, these rule-based answers keep the demo useful:
 * interview prep, cover-letter drafts, resume tips, skill gaps, 7-day plans.
 * The API response labels this mode as "built-in-assistant".
 */
public final class BuiltInCareerAssistant {
    private BuiltInCareerAssistant() {}

    public static String answer(String message, String context) {
        String m = message == null ? "" : message.toLowerCase(Locale.ROOT);
        String ctx = context == null ? "" : context;
        if (m.contains("cover letter")) return coverLetter(ctx);
        if (m.contains("7 day") || m.contains("7-day") || m.contains("preparation plan") || m.contains("study plan")) return sevenDayPlan();
        if (m.contains("resume")) return resumeTips();
        if (m.contains("skill gap") || m.contains("missing skill") || m.contains("learn")) return skillGap(ctx);
        if (m.contains("selenium")) return seleniumPrep();
        if (m.contains("spring boot") || m.contains("spring")) return springPrep();
        if (m.contains("manual testing") || m.contains("stlc") || m.contains("bug life")) return manualPrep();
        if (m.contains("sql") || m.contains("mysql")) return sqlPrep();
        if (m.contains("java")) return javaPrep();
        if (m.contains("walk-in") || m.contains("walk in") || m.contains("drive")) return walkInTips();
        if (m.contains("interview")) return interviewTips();
        return """
                I am your HireTrack AI Career Assistant (built-in demo mode).
                Try asking me:
                - "Prepare me for a Java interview"
                - "Spring Boot interview questions"
                - "Selenium automation prep"
                - "Write a cover letter for this job"
                - "Improve my resume"
                - "Give me a 7-day preparation plan"
                - "Walk-in drive tips"
                Tip: use the Skill Match page to see your match % for any job, then ask me about the missing skills.
                """;
    }

    private static String javaPrep() {
        return """
                Core Java interview prep (fresher level):
                - OOP: encapsulation, inheritance, polymorphism (overloading vs overriding), abstraction (interface vs abstract class)
                - Collections: ArrayList vs LinkedList, HashMap internal working, HashSet, Comparable vs Comparator
                - Exception handling: checked vs unchecked, try-catch-finally, custom exceptions
                - Strings: String vs StringBuilder vs StringBuffer, immutability
                - Java 8: Lambda expressions, Streams API (filter/map/collect), Optional
                - Multithreading basics: Thread vs Runnable, synchronized
                Practise: reverse a string, find duplicates in an array, second largest number, palindrome, Fibonacci.
                Connect answers to your project: "I used Streams and Collections in the skill-match service."
                """;
    }

    private static String springPrep() {
        return """
                Spring Boot interview prep:
                - What is Spring Boot? Auto-configuration, starter dependencies, embedded Tomcat
                - Annotations: @RestController, @Service, @Repository, @Autowired, @Entity
                - Dependency Injection and Inversion of Control
                - REST APIs: GET/POST/PUT/DELETE, status codes (200, 201, 400, 401, 404, 500)
                - Hibernate/JPA: ORM, entity mapping, JpaRepository, JPQL
                - application.properties, profiles, validation with @Valid
                - JWT basics: header.payload.signature, Authorization: Bearer token
                Project line: "HireTrack AI uses layered architecture - controller, service, repository - with MySQL and JWT login."
                """;
    }

    private static String seleniumPrep() {
        return """
                Selenium automation prep:
                - Locators: id, name, cssSelector, xpath (absolute vs relative), linkText
                - Waits: implicit vs explicit (WebDriverWait + ExpectedConditions) - always prefer explicit
                - Page Object Model: one class per page, locators + actions separated from tests
                - TestNG: @Test, @BeforeMethod, @DataProvider for data-driven testing, testng.xml suites
                - Handling alerts, frames, multiple windows, dropdowns (Select class)
                - Assertions: hard vs soft assert; screenshot on failure
                Project line: "I automated HireTrack AI flows with Selenium + Java + TestNG using POM and data-testid locators."
                """;
    }

    private static String manualPrep() {
        return """
                Manual testing prep:
                - SDLC vs STLC phases; test plan, test scenario, test case, RTM
                - Functional, smoke, sanity, regression, retesting, exploratory testing
                - Bug life cycle: New -> Assigned -> Open -> Fixed -> Retest -> Closed / Reopened
                - Severity vs Priority with examples
                - Test design: equivalence partitioning, boundary value analysis
                - Writing a good bug report: title, steps, expected vs actual, severity, screenshot
                Project line: "HireTrack AI has 70+ manual test cases with RTM and sample bug reports in the manual-testing folder."
                """;
    }

    private static String sqlPrep() {
        return """
                SQL / MySQL prep:
                - SELECT with WHERE, ORDER BY, LIMIT; DISTINCT, GROUP BY + HAVING
                - Joins: INNER, LEFT, RIGHT with examples
                - Aggregate functions: COUNT, SUM, AVG, MAX, MIN
                - Primary key, foreign key, unique, not null constraints
                - Second highest salary query; duplicate records query
                - DELETE vs TRUNCATE vs DROP
                Project line: "Reports in HireTrack AI use SQL aggregation for funnel and location-wise statistics."
                """;
    }

    private static String coverLetter(String context) {
        return """
                Here is a cover-letter draft you can personalise:

                Dear Hiring Team,

                I am a 2026 B.Tech graduate in Artificial Intelligence and Data Science, applying for the fresher role at your company. My skills include Core Java, Spring Boot, Hibernate, MySQL, React.js, Selenium automation with Java and TestNG, manual testing, Postman and REST Assured.

                I built HireTrack AI, an AI-powered job readiness platform with JWT login, a job application pipeline, resume skill matching, mock tests and an AI career assistant, and I tested it with manual test cases, Selenium automation and API testing. This project shows both my development and QA strengths.

                I am an immediate joiner and willing to relocate. I would welcome the opportunity to discuss how I can contribute to your team.

                Thank you for your consideration.
                """ + (context.isBlank() ? "" : "\nContext used: " + context);
    }

    private static String resumeTips() {
        return """
                Resume improvement tips for Java Full Stack + QA fresher roles:
                - Put skills in groups: Languages, Backend, Frontend, Database, Testing, Tools
                - Project bullets: what you built + tech + testing done (manual cases, Selenium, API tests)
                - Add GitHub, LinkedIn and portfolio links at the top; keep resume to 1 page
                - Mention internship work with tools: Spring Boot, REST APIs, MySQL CRUD
                - Add keywords from the job description only if you genuinely know them
                - Quantify: "70+ manual test cases", "6 Selenium test classes", "30+ mock questions"
                Never add any skill you cannot explain in the interview.
                """;
    }

    private static String skillGap(String context) {
        return """
                Skill-gap advice:
                1. Open the Skill Match page and paste the job skills to get your match %.
                2. Pick the top 2 missing skills only - do not try to learn everything at once.
                3. For each missing skill, build one small feature and add it to GitHub.
                4. Update your resume skills section only after you can explain the basics.
                Common fresher gaps: REST Assured API testing, TestNG DataProvider, SQL joins, Spring Boot validation and exception handling.
                """ + (context.isBlank() ? "" : "\nYour context: " + context);
    }

    private static String sevenDayPlan() {
        return """
                7-day preparation plan (Java Full Stack + QA):
                Day 1: Core Java OOP + Collections + 10 coding questions
                Day 2: Spring Boot REST APIs, annotations, Hibernate/JPA, MySQL joins
                Day 3: React basics - components, props/state, forms, API calls with fetch
                Day 4: Manual testing - STLC, test cases, bug life cycle, severity vs priority
                Day 5: Selenium + TestNG - locators, waits, POM, DataProvider; run your suite
                Day 6: API testing - Postman collection + REST Assured assertions; JWT basics
                Day 7: Mock tests in HireTrack AI, project explanation practice (2 minutes), HR questions
                Daily: apply to 10-15 jobs, update your pipeline, follow up after 5-7 days.
                """;
    }

    private static String walkInTips() {
        return """
                Walk-in drive tips:
                - Carry: updated resume (5 copies), Aadhaar/PAN copy, passport photos, academic certificates, pen
                - Reach 30 minutes early; dress formal; keep phone on silent
                - Prepare: 1-minute self introduction, project explanation, basic Java/SQL/testing questions
                - Note HR name, company, role and next steps in your Walk-in Tracker the same day
                - Never pay any fee for a job or walk-in drive.
                """;
    }

    private static String interviewTips() {
        return """
                Interview tips for freshers:
                - Self introduction: education, skills, internship, projects, why this role (60-90 seconds)
                - Explain one project deeply: problem, your role, tech stack, testing done, challenges
                - Be honest about gaps: "My frontend skill is React.js, and I can learn new frameworks quickly."
                - Ask one good question at the end: team structure, training, tech stack
                - Follow up with a thank-you message within 24 hours.
                """;
    }
}

