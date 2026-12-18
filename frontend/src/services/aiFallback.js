// Honest offline fallback for the AI Career Assistant (mirrors backend
// BuiltInCareerAssistant). Used when the Spring Boot backend / Spring AI
// model is not reachable. The UI labels this mode clearly.
export function careerAssistantAnswer(message, context = "") {
  const m = String(message || "").toLowerCase();
  if (m.includes("cover letter")) return coverLetter(context);
  if (m.includes("7 day") || m.includes("7-day") || m.includes("preparation plan") || m.includes("study plan")) return sevenDayPlan();
  if (m.includes("resume")) return resumeTips();
  if (m.includes("skill gap") || m.includes("missing skill") || m.includes("learn")) return skillGap(context);
  if (m.includes("selenium")) return seleniumPrep();
  if (m.includes("spring")) return springPrep();
  if (m.includes("manual testing") || m.includes("stlc") || m.includes("bug life")) return manualPrep();
  if (m.includes("sql") || m.includes("mysql")) return sqlPrep();
  if (m.includes("java")) return javaPrep();
  if (m.includes("walk-in") || m.includes("walk in") || m.includes("drive")) return walkInTips();
  if (m.includes("interview")) return interviewTips();
  return [
    "I am your HireTrack AI Career Assistant (built-in demo mode).",
    "Try asking me:",
    '- "Prepare me for a Java interview"',
    '- "Spring Boot interview questions"',
    '- "Selenium automation prep"',
    '- "Write a cover letter for this job"',
    '- "Improve my resume"',
    '- "Give me a 7-day preparation plan"',
    '- "Walk-in drive tips"',
    "Tip: use the Skill Match page to see your match % for any job, then ask me about the missing skills."
  ].join("\n");
}

function javaPrep() {
  return [
    "Core Java interview prep (fresher level):",
    "- OOP: encapsulation, inheritance, polymorphism (overloading vs overriding), abstraction (interface vs abstract class)",
    "- Collections: ArrayList vs LinkedList, HashMap internal working, HashSet, Comparable vs Comparator",
    "- Exception handling: checked vs unchecked, try-catch-finally, custom exceptions",
    "- Strings: String vs StringBuilder vs StringBuffer, immutability",
    "- Java 8: Lambda expressions, Streams API (filter/map/collect), Optional",
    "Practise: reverse a string, find duplicates, second largest number, palindrome, Fibonacci.",
    'Project line: "I used Streams and Collections in the HireTrack AI skill-match service."'
  ].join("\n");
}

function springPrep() {
  return [
    "Spring Boot interview prep:",
    "- Auto-configuration, starter dependencies, embedded Tomcat",
    "- Annotations: @RestController, @Service, @Repository, @Autowired, @Entity",
    "- Dependency Injection and Inversion of Control",
    "- REST APIs: GET/POST/PUT/DELETE, status codes 200/201/400/401/404/500",
    "- Hibernate/JPA: ORM, entity mapping, JpaRepository, JPQL",
    "- JWT basics: header.payload.signature, Authorization: Bearer token",
    'Project line: "HireTrack AI uses layered architecture with MySQL and JWT login."'
  ].join("\n");
}

function seleniumPrep() {
  return [
    "Selenium automation prep:",
    "- Locators: id, name, cssSelector, xpath, linkText",
    "- Explicit waits: WebDriverWait + ExpectedConditions (prefer over Thread.sleep)",
    "- Page Object Model: one class per page, locators + actions separated from tests",
    "- TestNG: @Test, @BeforeMethod, @DataProvider, testng.xml suites",
    "- Alerts, frames, windows, dropdowns (Select class); hard vs soft assertions",
    'Project line: "I automated HireTrack AI flows with Selenium + Java + TestNG using POM."'
  ].join("\n");
}

function manualPrep() {
  return [
    "Manual testing prep:",
    "- SDLC vs STLC; test plan, test scenario, test case, RTM",
    "- Functional, smoke, sanity, regression, retesting, exploratory testing",
    "- Bug life cycle: New -> Assigned -> Open -> Fixed -> Retest -> Closed / Reopened",
    "- Severity (impact) vs Priority (urgency) with examples",
    "- Equivalence partitioning and boundary value analysis",
    'Project line: "HireTrack AI has 70+ manual test cases with RTM and sample bug reports."'
  ].join("\n");
}

function sqlPrep() {
  return [
    "SQL / MySQL prep:",
    "- WHERE, ORDER BY, LIMIT, DISTINCT, GROUP BY + HAVING",
    "- INNER / LEFT / RIGHT joins with examples",
    "- COUNT, SUM, AVG, MAX, MIN; primary key vs foreign key",
    "- Second highest salary and duplicate records queries",
    "- DELETE vs TRUNCATE vs DROP",
    'Project line: "HireTrack AI reports use SQL aggregation for funnel statistics."'
  ].join("\n");
}

function coverLetter(context) {
  return [
    "Here is a cover-letter draft you can personalise:",
    "",
    "Dear Hiring Team,",
    "",
    "I am a 2026 B.Tech graduate in Artificial Intelligence and Data Science, applying for the fresher role at your company. My skills include Core Java, Spring Boot, Hibernate, MySQL, React.js, Selenium automation with Java and TestNG, manual testing, Postman and REST Assured.",
    "",
    "I built HireTrack AI, an AI-powered job readiness platform with JWT login, a job application pipeline, resume skill matching, mock tests and an AI career assistant, and I tested it with manual test cases, Selenium automation and API testing.",
    "",
    "I am an immediate joiner and willing to relocate. I would welcome the opportunity to discuss how I can contribute to your team.",
    "",
    "Thank you for your consideration.",
    context ? `\nContext used: ${context}` : ""
  ].join("\n");
}

function resumeTips() {
  return [
    "Resume improvement tips for Java Full Stack + QA fresher roles:",
    "- Group skills: Languages, Backend, Frontend, Database, Testing, Tools",
    "- Project bullets: what you built + tech + testing done (manual cases, Selenium, API tests)",
    "- GitHub, LinkedIn and portfolio links at the top; keep it to 1 page",
    "- Quantify: '70+ manual test cases', 'Selenium test classes', '36 mock questions'",
    "- Add job-description keywords only if you genuinely know them",
    "Never add any skill you cannot explain in the interview."
  ].join("\n");
}

function skillGap(context) {
  return [
    "Skill-gap advice:",
    "1. Open Skill Match and paste the job skills to get your match %.",
    "2. Pick the top 2 missing skills only.",
    "3. Build one small feature per missing skill and add it to GitHub.",
    "4. Update your resume only after you can explain the basics.",
    "Common fresher gaps: REST Assured, TestNG DataProvider, SQL joins, Spring Boot validation.",
    context ? `\nYour context: ${context}` : ""
  ].join("\n");
}

function sevenDayPlan() {
  return [
    "7-day preparation plan (Java Full Stack + QA):",
    "Day 1: Core Java OOP + Collections + 10 coding questions",
    "Day 2: Spring Boot REST APIs, Hibernate/JPA, MySQL joins",
    "Day 3: React basics - components, props/state, forms, API calls",
    "Day 4: Manual testing - STLC, test cases, bug life cycle, severity vs priority",
    "Day 5: Selenium + TestNG - locators, waits, POM, DataProvider",
    "Day 6: API testing - Postman + REST Assured; JWT basics",
    "Day 7: HireTrack AI mock tests, 2-minute project explanation, HR questions",
    "Daily: apply to 10-15 jobs, update your pipeline, follow up after 5-7 days."
  ].join("\n");
}

function walkInTips() {
  return [
    "Walk-in drive tips:",
    "- Carry: resume x5, Aadhaar/PAN copy, passport photos, academic certificates, pen",
    "- Reach 30 minutes early; formal dress; phone on silent",
    "- Prepare: 1-minute introduction, project explanation, Java/SQL/testing basics",
    "- Record HR name, company and next steps in the Walk-in Tracker the same day",
    "- Never pay any fee for a job or walk-in drive."
  ].join("\n");
}

function interviewTips() {
  return [
    "Interview tips for freshers:",
    "- Self introduction in 60-90 seconds: education, skills, internship, projects, why this role",
    "- Explain one project deeply: problem, your role, tech stack, testing done, challenges",
    '- Be honest about gaps: "My frontend skill is React.js; I can learn new frameworks quickly."',
    "- Ask one good question at the end: team structure, training, tech stack",
    "- Send a thank-you follow-up within 24 hours."
  ].join("\n");
}
