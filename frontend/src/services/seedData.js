// Seed/demo data shown when the Spring Boot backend is offline (demo mode).
// Company names are fictional sample data for demonstration.
export const DEMO_USERS = [
  { name: "Demo Candidate", email: "candidate@hiretrack.demo", password: "Demo@123", role: "CANDIDATE", location: "Bommanahalli, Bengaluru",
     skills: "Core Java, Spring Boot, Hibernate, MySQL, React.js, JavaScript, HTML, CSS, Selenium, TestNG, Manual Testing, Postman, REST Assured, Spring AI, JWT, Git" },
  { name: "Demo Recruiter", email: "recruiter@hiretrack.demo", password: "Demo@123", role: "RECRUITER", location: "Hyderabad", skills: "Recruitment, Screening" },
  { name: "Demo Admin", email: "admin@hiretrack.demo", password: "Demo@123", role: "ADMIN", location: "Bengaluru", skills: "Administration" }
];

const inDays = (n) => { const d = new Date(); d.setDate(d.getDate() + n); return d.toISOString().slice(0, 10); };

export const SEED_JOBS = [
  { id: 1, company: "TechNova Solutions", title: "Java Full Stack Developer - Fresher", location: "Bangalore", experience: "0-1 years", salaryMinLpa: 3.5, salaryMaxLpa: 5.0, skillsRequired: "Core Java, Spring Boot, Hibernate, MySQL, React.js, REST APIs", deadline: inDays(12), sourceLink: "https://example.com/jobs/technova-java", description: "Build REST APIs with Spring Boot and React screens. Immediate joiners preferred." },
  { id: 2, company: "QualityEdge Labs", title: "Automation Test Engineer - Fresher", location: "Hyderabad", experience: "0-2 years", salaryMinLpa: 3.0, salaryMaxLpa: 4.5, skillsRequired: "Selenium, Java, TestNG, Manual Testing, Postman", deadline: inDays(9), sourceLink: "https://example.com/jobs/qualityedge-qa", description: "Write Selenium automation with Page Object Model and manual test cases." },
  { id: 3, company: "CloudServe India", title: "Software Developer Trainee", location: "Chennai", experience: "0-1 years", salaryMinLpa: 2.8, salaryMaxLpa: 4.0, skillsRequired: "Core Java, SQL, HTML, CSS, JavaScript", deadline: inDays(15), sourceLink: "https://example.com/jobs/cloudserve-trainee", description: "Graduate trainee programme with Java and web fundamentals." },
  { id: 4, company: "DataWorks AP", title: "Junior QA Engineer", location: "Vijayawada", experience: "0-1 years", salaryMinLpa: 2.5, salaryMaxLpa: 3.5, skillsRequired: "Manual Testing, SQL, Jira, API Testing, Postman", deadline: inDays(7), sourceLink: "https://example.com/jobs/dataworks-qa", description: "Functional and API testing for web applications." },
  { id: 5, company: "FinBridge Systems", title: "Spring Boot Developer", location: "Remote India", experience: "0-2 years", salaryMinLpa: 4.0, salaryMaxLpa: 6.0, skillsRequired: "Spring Boot, Spring AI, Hibernate, MySQL, REST APIs, JWT", deadline: inDays(20), sourceLink: "https://example.com/jobs/finbridge-spring", description: "Backend APIs with Spring AI features. Remote across India." },
  { id: 6, company: "HealthSoft Technologies", title: "Manual Tester - Fresher", location: "Visakhapatnam", experience: "0-1 years", salaryMinLpa: 2.5, salaryMaxLpa: 3.2, skillsRequired: "Manual Testing, STLC, Bug Life Cycle, SQL", deadline: inDays(6), sourceLink: "https://example.com/jobs/healthsoft-manual", description: "Test case design and defect tracking for healthcare web app." },
  { id: 7, company: "EduSpark Learning", title: "React + Java Developer", location: "Bangalore", experience: "0-1 years", salaryMinLpa: 3.2, salaryMaxLpa: 4.8, skillsRequired: "React.js, JavaScript, Core Java, Spring Boot, MySQL", deadline: inDays(11), sourceLink: "https://example.com/jobs/eduspark-fullstack", description: "Full stack features for a learning platform." },
  { id: 8, company: "RetailIQ", title: "QA Automation Engineer", location: "Hyderabad", experience: "0-2 years", salaryMinLpa: 3.5, salaryMaxLpa: 5.5, skillsRequired: "Selenium, TestNG, REST Assured, Java, Maven", deadline: inDays(14), sourceLink: "https://example.com/jobs/retailiq-qa", description: "UI and API automation for e-commerce platform." }
];

export const SEED_APPLICATIONS = [
  { id: 1, jobId: 1, stage: "TECHNICAL", appliedDate: inDays(-6), followUpDate: inDays(2), notes: "Technical round scheduled. Revise Spring Boot + SQL joins.", matchScore: 92 },
  { id: 2, jobId: 2, stage: "SCREENING", appliedDate: inDays(-4), followUpDate: inDays(3), notes: "HR screening call done. Prepare Selenium POM explanation.", matchScore: 88 },
  { id: 3, jobId: 5, stage: "APPLIED", appliedDate: inDays(-2), followUpDate: inDays(5), notes: "Applied via careers page. Follow up in 5 days.", matchScore: 85 },
  { id: 4, jobId: 4, stage: "APPLIED", appliedDate: inDays(-1), followUpDate: inDays(6), notes: "Applied. Vijayawada, willing to relocate.", matchScore: 76 },
  { id: 5, jobId: 7, stage: "SAVED", appliedDate: "", followUpDate: inDays(1), notes: "Saved - apply after updating resume bullets.", matchScore: 90 },
  { id: 6, jobId: 3, stage: "HR", appliedDate: inDays(-10), followUpDate: inDays(1), notes: "HR round done. Awaiting offer discussion.", matchScore: 74 }
];

export const SEED_WALKINS = [
  { id: 1, company: "TechNova Solutions", role: "Java Developer Trainee", driveDate: inDays(3), reportingTime: "9:30 AM", city: "Bangalore", venue: "TechNova Campus, Electronic City, Bengaluru", eligibility: "B.Tech 2024/2025/2026, 0-1 years, Core Java basics", documents: "Resume x5, Aadhaar copy, passport photos, academic certificates", status: "UPCOMING" },
  { id: 2, company: "QualityEdge Labs", role: "QA Fresher", driveDate: inDays(5), reportingTime: "10:00 AM", city: "Hyderabad", venue: "QualityEdge Office, HITEC City, Hyderabad", eligibility: "Any graduate 2024-2026, manual testing knowledge", documents: "Resume, ID proof, certificates", status: "UPCOMING" },
  { id: 3, company: "DataWorks AP", role: "Junior QA Engineer", driveDate: inDays(8), reportingTime: "9:00 AM", city: "Vijayawada", venue: "DataWorks, MG Road, Vijayawada", eligibility: "B.Tech/B.Sc Computers, SQL basics", documents: "Resume x3, Aadhaar copy, photos", status: "UPCOMING" },
  { id: 4, company: "CloudServe India", role: "Software Trainee", driveDate: inDays(10), reportingTime: "9:30 AM", city: "Chennai", venue: "CloudServe, OMR, Chennai", eligibility: "B.Tech 2025/2026, aptitude + Java basics", documents: "Resume, certificates, ID proof", status: "UPCOMING" }
];

export const SEED_QUESTIONS = [
 {
  "id": 1,
  "category": "Core Java",
  "question": "Which keyword is used to inherit a class in Java?",
  "options": {
   "A": "implements",
   "B": "extends",
   "C": "inherits",
   "D": "super"
  },
  "correctOption": "B",
  "explanation": "A class extends another class; implements is for interfaces."
 },
 {
  "id": 2,
  "category": "Core Java",
  "question": "What is the default value of an int instance variable?",
  "options": {
   "A": "null",
   "B": "0",
   "C": "1",
   "D": "undefined"
  },
  "correctOption": "B",
  "explanation": "Numeric primitive fields default to 0."
 },
 {
  "id": 3,
  "category": "Core Java",
  "question": "Which collection does not allow duplicate elements?",
  "options": {
   "A": "ArrayList",
   "B": "LinkedList",
   "C": "HashSet",
   "D": "Vector"
  },
  "correctOption": "C",
  "explanation": "Set implementations store unique elements."
 },
 {
  "id": 4,
  "category": "Core Java",
  "question": "String objects in Java are:",
  "options": {
   "A": "Mutable",
   "B": "Immutable",
   "C": "Primitive",
   "D": "Static"
  },
  "correctOption": "B",
  "explanation": "String is immutable; operations create new objects."
 },
 {
  "id": 5,
  "category": "Core Java",
  "question": "Which method is the entry point of a Java program?",
  "options": {
   "A": "start()",
   "B": "run()",
   "C": "main()",
   "D": "init()"
  },
  "correctOption": "C",
  "explanation": "public static void main(String[] args) is the entry point."
 },
 {
  "id": 6,
  "category": "Core Java",
  "question": "Which exception is unchecked?",
  "options": {
   "A": "IOException",
   "B": "SQLException",
   "C": "NullPointerException",
   "D": "ClassNotFoundException"
  },
  "correctOption": "C",
  "explanation": "NullPointerException extends RuntimeException."
 },
 {
  "id": 7,
  "category": "Spring Boot",
  "question": "@RestController is a combination of:",
  "options": {
   "A": "@Controller + @ResponseBody",
   "B": "@Service + @Repository",
   "C": "@Component + @Bean",
   "D": "@Entity + @Table"
  },
  "correctOption": "A",
  "explanation": "@RestController = @Controller + @ResponseBody."
 },
 {
  "id": 8,
  "category": "Spring Boot",
  "question": "Which annotation injects a dependency?",
  "options": {
   "A": "@Inject only",
   "B": "@Autowired",
   "C": "@Value only",
   "D": "@Bean only"
  },
  "correctOption": "B",
  "explanation": "@Autowired performs dependency injection by type."
 },
 {
  "id": 9,
  "category": "Spring Boot",
  "question": "Spring Boot embedded server by default is:",
  "options": {
   "A": "Jetty",
   "B": "Undertow",
   "C": "Tomcat",
   "D": "WebLogic"
  },
  "correctOption": "C",
  "explanation": "spring-boot-starter-web brings embedded Apache Tomcat."
 },
 {
  "id": 10,
  "category": "Spring Boot",
  "question": "Which file holds Spring Boot configuration?",
  "options": {
   "A": "web.xml",
   "B": "application.properties",
   "C": "pom.xml",
   "D": "beans.xml"
  },
  "correctOption": "B",
  "explanation": "application.properties / application.yml."
 },
 {
  "id": 11,
  "category": "Spring Boot",
  "question": "HTTP status for successful resource creation is:",
  "options": {
   "A": "200",
   "B": "201",
   "C": "204",
   "D": "301"
  },
  "correctOption": "B",
  "explanation": "201 Created."
 },
 {
  "id": 12,
  "category": "Spring Boot",
  "question": "Hibernate is used for:",
  "options": {
   "A": "ORM mapping objects to tables",
   "B": "Writing HTML",
   "C": "Compiling Java",
   "D": "Sending email"
  },
  "correctOption": "A",
  "explanation": "Hibernate is an ORM framework."
 },
 {
  "id": 13,
  "category": "Selenium",
  "question": "Which locator is generally fastest and most reliable?",
  "options": {
   "A": "XPath",
   "B": "CSS selector",
   "C": "ID",
   "D": "Link text"
  },
  "correctOption": "C",
  "explanation": "ID is unique and fast when available."
 },
 {
  "id": 14,
  "category": "Selenium",
  "question": "Explicit wait in Selenium uses:",
  "options": {
   "A": "Thread.sleep",
   "B": "WebDriverWait with ExpectedConditions",
   "C": "ImplicitlyWait only",
   "D": "FluentWait only"
  },
  "correctOption": "B",
  "explanation": "WebDriverWait + ExpectedConditions is explicit wait."
 },
 {
  "id": 15,
  "category": "Selenium",
  "question": "POM in Selenium stands for:",
  "options": {
   "A": "Page Object Model",
   "B": "Project Object Method",
   "C": "Page Order Management",
   "D": "Program Object Model"
  },
  "correctOption": "A",
  "explanation": "Page Object Model separates page locators/actions from tests."
 },
 {
  "id": 16,
  "category": "Selenium",
  "question": "Which TestNG annotation supplies data-driven test data?",
  "options": {
   "A": "@BeforeMethod",
   "B": "@DataProvider",
   "C": "@Parameters only",
   "D": "@Factory only"
  },
  "correctOption": "B",
  "explanation": "@DataProvider feeds multiple data rows to a test."
 },
 {
  "id": 17,
  "category": "Selenium",
  "question": "To handle a browser alert you use:",
  "options": {
   "A": "driver.switchTo().alert()",
   "B": "driver.navigate().alert()",
   "C": "driver.alert()",
   "D": "driver.switchTo().frame()"
  },
  "correctOption": "A",
  "explanation": "switchTo().alert() then accept/dismiss."
 },
 {
  "id": 18,
  "category": "Selenium",
  "question": "Which method clicks an element?",
  "options": {
   "A": "element.press()",
   "B": "element.click()",
   "C": "element.tap()",
   "D": "element.submit() only"
  },
  "correctOption": "B",
  "explanation": "WebElement.click() clicks the element."
 },
 {
  "id": 19,
  "category": "Manual Testing",
  "question": "STLC stands for:",
  "options": {
   "A": "Software Testing Life Cycle",
   "B": "System Test Logic Cycle",
   "C": "Software Test Level Code",
   "D": "Standard Testing Life Code"
  },
  "correctOption": "A",
  "explanation": "Software Testing Life Cycle."
 },
 {
  "id": 20,
  "category": "Manual Testing",
  "question": "Smoke testing is done to check:",
  "options": {
   "A": "Every minor feature",
   "B": "Basic critical functionality works",
   "C": "Only UI colours",
   "D": "Database backup"
  },
  "correctOption": "B",
  "explanation": "Smoke testing verifies the build is stable for further testing."
 },
 {
  "id": 21,
  "category": "Manual Testing",
  "question": "Bug life cycle correct order is:",
  "options": {
   "A": "Closed -> New -> Fixed",
   "B": "New -> Assigned -> Open -> Fixed -> Retest -> Closed",
   "C": "Fixed -> New -> Closed",
   "D": "Open -> Closed -> New"
  },
  "correctOption": "B",
  "explanation": "Standard bug life cycle flow."
 },
 {
  "id": 22,
  "category": "Manual Testing",
  "question": "Severity means:",
  "options": {
   "A": "Business urgency to fix",
   "B": "Impact of the defect on the application",
   "C": "Who reported the bug",
   "D": "Time to fix only"
  },
  "correctOption": "B",
  "explanation": "Severity = impact; Priority = urgency."
 },
 {
  "id": 23,
  "category": "Manual Testing",
  "question": "Regression testing ensures:",
  "options": {
   "A": "New code did not break existing features",
   "B": "Only new features work",
   "C": "Performance is high",
   "D": "UI is colourful"
  },
  "correctOption": "A",
  "explanation": "Regression checks existing functionality after changes."
 },
 {
  "id": 24,
  "category": "Manual Testing",
  "question": "RTM stands for:",
  "options": {
   "A": "Requirement Traceability Matrix",
   "B": "Regression Test Method",
   "C": "Release Test Management",
   "D": "Requirement Test Model"
  },
  "correctOption": "A",
  "explanation": "RTM maps requirements to test cases."
 },
 {
  "id": 25,
  "category": "SQL",
  "question": "Which clause filters groups after GROUP BY?",
  "options": {
   "A": "WHERE",
   "B": "HAVING",
   "C": "ORDER BY",
   "D": "LIMIT"
  },
  "correctOption": "B",
  "explanation": "HAVING filters aggregated groups."
 },
 {
  "id": 26,
  "category": "SQL",
  "question": "INNER JOIN returns:",
  "options": {
   "A": "All left rows",
   "B": "Matching rows from both tables",
   "C": "All right rows",
   "D": "Cross product"
  },
  "correctOption": "B",
  "explanation": "Inner join returns only matching rows."
 },
 {
  "id": 27,
  "category": "SQL",
  "question": "Which function counts rows?",
  "options": {
   "A": "SUM()",
   "B": "COUNT()",
   "C": "AVG()",
   "D": "MAX()"
  },
  "correctOption": "B",
  "explanation": "COUNT() returns number of rows."
 },
 {
  "id": 28,
  "category": "SQL",
  "question": "Primary key must be:",
  "options": {
   "A": "Nullable and duplicate",
   "B": "Unique and not null",
   "C": "Always text",
   "D": "Foreign key"
  },
  "correctOption": "B",
  "explanation": "Primary key uniquely identifies a row."
 },
 {
  "id": 29,
  "category": "SQL",
  "question": "DELETE vs TRUNCATE:",
  "options": {
   "A": "Both drop table",
   "B": "TRUNCATE removes all rows faster and cannot use WHERE",
   "C": "DELETE removes table structure",
   "D": "No difference"
  },
  "correctOption": "B",
  "explanation": "TRUNCATE is DDL, removes all rows, no WHERE."
 },
 {
  "id": 30,
  "category": "SQL",
  "question": "Which keyword removes duplicate rows in SELECT?",
  "options": {
   "A": "UNIQUE",
   "B": "DISTINCT",
   "C": "GROUP",
   "D": "ONLY"
  },
  "correctOption": "B",
  "explanation": "SELECT DISTINCT removes duplicates."
 },
 {
  "id": 31,
  "category": "Aptitude",
  "question": "If a train travels 60 km in 45 minutes, its speed is:",
  "options": {
   "A": "60 km/h",
   "B": "75 km/h",
   "C": "80 km/h",
   "D": "90 km/h"
  },
  "correctOption": "C",
  "explanation": "60 / 0.75 = 80 km/h."
 },
 {
  "id": 32,
  "category": "Aptitude",
  "question": "15% of 200 is:",
  "options": {
   "A": "20",
   "B": "25",
   "C": "30",
   "D": "35"
  },
  "correctOption": "C",
  "explanation": "0.15 x 200 = 30."
 },
 {
  "id": 33,
  "category": "Aptitude",
  "question": "Next number: 2, 6, 12, 20, 30, ?",
  "options": {
   "A": "36",
   "B": "40",
   "C": "42",
   "D": "44"
  },
  "correctOption": "C",
  "explanation": "Differences increase by 2: +4,+6,+8,+10,+12 = 42."
 },
 {
  "id": 34,
  "category": "Aptitude",
  "question": "A can do work in 10 days, B in 15 days. Together they finish in:",
  "options": {
   "A": "5 days",
   "B": "6 days",
   "C": "8 days",
   "D": "12 days"
  },
  "correctOption": "B",
  "explanation": "1/10+1/15=1/6, so 6 days."
 },
 {
  "id": 35,
  "category": "Aptitude",
  "question": "If cost price is Rs.800 and selling price Rs.920, profit % is:",
  "options": {
   "A": "10%",
   "B": "12%",
   "C": "15%",
   "D": "20%"
  },
  "correctOption": "C",
  "explanation": "120/800 x 100 = 15%."
 },
 {
  "id": 36,
  "category": "Aptitude",
  "question": "Odd one out: 3, 5, 7, 9, 11",
  "options": {
   "A": "3",
   "B": "7",
   "C": "9",
   "D": "11"
  },
  "correctOption": "C",
  "explanation": "9 is not a prime number."
 }
];

export const LOCATIONS = ["Bangalore", "Hyderabad", "Chennai", "Vijayawada", "Visakhapatnam", "Guntur", "Nellore", "Tirupati", "Remote India"];
export const STAGES = ["SAVED", "APPLIED", "SCREENING", "TECHNICAL", "HR", "OFFER", "REJECTED"];
