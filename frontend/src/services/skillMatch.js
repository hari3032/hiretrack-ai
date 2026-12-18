// Resume skill-match logic (mirrors backend SkillMatchService).
// Normalises aliases so "ReactJS" matches "React.js", "Core Java" matches "Java", etc.
const ALIASES = {
  "core java": "java", "advanced java": "java", reactjs: "react.js", react: "react.js",
  js: "javascript", springboot: "spring boot", "rest api": "rest apis", restful: "rest apis",
  "selenium webdriver": "selenium", "automation testing": "selenium", sql: "mysql",
  html5: "html", css3: "css"
};

const LEARNING_TIPS = {
  "spring boot": "Build one REST API project with Spring Boot + MySQL and test it in Postman.",
  selenium: "Automate a login + search flow with Selenium WebDriver, TestNG and Page Object Model.",
  "react.js": "Build a small React CRUD screen with forms, filters and API calls.",
  hibernate: "Map 3 entities with Hibernate/JPA relationships and write JPQL queries.",
  "rest assured": "Write REST Assured tests for GET/POST APIs with status and JSON assertions.",
  "spring ai": "Add a Spring AI ChatClient chatbot endpoint with a fallback response.",
  testng: "Use TestNG annotations, DataProvider and testng.xml suites in your automation project.",
  mysql: "Practise joins, group by and subqueries on a sample HR database."
};

export function normaliseSkills(skills) {
  if (!skills) return [];
  const set = new Set();
  String(skills).split(/[,;/|]/).forEach((s) => {
    const clean = s.trim().toLowerCase();
    if (clean) set.add(ALIASES[clean] || clean);
  });
  return [...set];
}

export function computeSkillMatch(candidateSkills, jobSkills) {
  const candidate = new Set(normaliseSkills(candidateSkills));
  const job = normaliseSkills(jobSkills);
  if (job.length === 0) {
    return { matchPercent: 0, matchedSkills: [], missingSkills: [],
             suggestions: ["Add the job's required skills to compute a match score."] };
  }
  const matchedSkills = job.filter((s) => candidate.has(s)).sort();
  const missingSkills = job.filter((s) => !candidate.has(s)).sort();
  const matchPercent = Math.round((matchedSkills.length * 100) / job.length);
  const suggestions = missingSkills.map((skill) =>
    LEARNING_TIPS[skill] || `Learn ${skill} basics and add one small project/feature using it to your resume.`);
  if (missingSkills.length === 0) {
    suggestions.push("Strong match - prepare project explanation and mock tests for this role.");
  }
  return { matchPercent, matchedSkills, missingSkills, suggestions };
}
