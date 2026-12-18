# HireTrack AI — AI-Powered Job Readiness & Application Tracker for Freshers

![Java](https://img.shields.io/badge/Core%20Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-green)
![Spring AI](https://img.shields.io/badge/Spring%20AI-ChatClient-blue)
![React](https://img.shields.io/badge/React.js-JavaScript-61dafb)
![MySQL](https://img.shields.io/badge/MySQL-SQL-blue)
![Selenium](https://img.shields.io/badge/Selenium-TestNG-brightgreen)

**HireTrack AI** is an advanced full-stack + QA project built by a fresher, for freshers.
It helps Indian IT job seekers track job applications, measure resume skill match,
prepare with mock tests and an AI career assistant, and never miss a walk-in drive —
while demonstrating Java Full Stack development, manual testing, Selenium automation
and API testing in one real product.

> Personal story for interviews: *"As a 2026 fresher applying to Java and QA roles
> across Bangalore, Hyderabad, Chennai and Andhra Pradesh, I was tracking applications
> in notes and spreadsheets. So I built HireTrack AI to manage my own job search —
> pipeline, skill match, mock tests, walk-ins — and tested it like a real QA engineer."*

## Why this stands out in the present Indian fresher market

Most fresher projects are e-commerce or food-delivery clones. HireTrack AI is different:

- **Real problem, real user** — every fresher in India tracks applications, walk-ins and skill gaps.
- **Development + QA in one project** — recruiters for Java roles see Spring Boot/Hibernate/MySQL/React;
  QA recruiters see manual test cases, Selenium POM automation, REST Assured and Postman.
- **AI feature with honesty** — Spring AI chatbot with a clearly-labelled built-in fallback,
  so the demo never breaks without an API key.
- **Indian-market details** — Bangalore/Hyderabad/Chennai/AP locations, salary in LPA,
  walk-in drives with documents checklist, aptitude mock tests, immediate-joiner context.

## Features

| Module | What it does |
|---|---|
| **Auth & Roles** | Register/login with JWT basics, Candidate / Recruiter / Admin roles, role-based actions (only Recruiter/Admin can delete jobs), PBKDF2 password hashing |
| **Dashboard** | Applications by stage, interview conversion rate, average skill match, upcoming walk-ins, weekly trend chart, recent activity/audit feed |
| **Jobs** | CRUD, company/role/location (Bangalore, Hyderabad, Chennai, AP cities, Remote India), experience, salary in LPA, skills, deadline, source link, search/filter/sort/pagination |
| **Application Pipeline** | Kanban board Saved → Applied → Screening → Technical → HR → Offer / Rejected, move buttons, notes, applied/follow-up dates, audit trail on stage change |
| **Resume Skill Match** | Match % with alias normalisation (ReactJS = React.js, Core Java = Java), matched/missing skills, learning suggestions |
| **AI Career Assistant** | Spring AI `ChatClient` career coach; built-in fallback for interview prep, cover letters, resume tips, skill gaps, 7-day plans; quick-action buttons; mode label |
| **Mock Tests** | 36-question bank (Core Java, Spring Boot, Selenium, Manual Testing, SQL, Aptitude), timer, score, explanations, attempt history |
| **Walk-in Tracker** | Company, date/reporting time, venue city, eligibility, documents checklist, upcoming filter, CRUD |
| **Reports** | Application funnel, location-wise and role-wise stats, CSV export |
| **Global Search** | Search jobs and walk-ins from the top bar |

## Tech stack (mapped to resume skills)

| Area | Skills used |
|---|---|
| Backend | Core/advanced Java 17, Spring Boot, Spring Framework, Hibernate/JPA, REST APIs/JSON, JWT Authentication basics, Spring AI |
| Database | MySQL, SQL (schema, seed data, aggregation report queries) |
| Frontend | React.js, JavaScript, HTML, CSS (responsive, no CSS framework) |
| Manual Testing | SDLC/STLC, functional/smoke/sanity/regression/negative cases, test case design, bug life cycle, RTM |
| Automation | Selenium WebDriver with Java, TestNG, Page Object Model, data-driven testing (@DataProvider), explicit waits, Maven |
| API Testing | REST Assured (Java/TestNG), Postman collection |
| Process | Agile/Scrum concepts, Jira-style pipeline, Git/GitHub ready, Apache Tomcat (embedded) |

## Architecture

```mermaid
flowchart LR
    subgraph Frontend["React.js Frontend (5174)"]
        UI[Dashboard / Jobs / Pipeline / Skill Match / AI Assistant / Mock Tests / Walk-ins / Reports]
    end
    subgraph Backend["Spring Boot Backend (8080)"]
        C[Controllers] --> S[Services]
        S --> R[Repositories - Hibernate/JPA]
        S --> AI[Spring AI ChatClient + Built-in Fallback]
        S --> JWT[JWT Auth Interceptor]
    end
    DB[(MySQL hiretrack_ai)]
    UI -->|REST APIs + Bearer JWT| C
    R --> DB
    subgraph Testing["Testing"]
        SEL[Selenium + TestNG POM]
        RA[REST Assured]
        PM[Postman Collection]
        MT[74 Manual Test Cases + RTM]
    end
    SEL --> UI
    RA --> C
    PM --> C
```

Layered backend: `controller → service → repository → entity`, with DTOs,
Bean Validation, global exception handling and an audit trail.
Frontend works in **demo mode** with clearly-labelled seed data when the backend
is offline, and switches to live MySQL data after login when the backend is running.

## Demo accounts

| Role | Email | Password |
|---|---|---|
| Candidate | candidate@hiretrack.demo | Demo@123 |
| Recruiter | recruiter@hiretrack.demo | Demo@123 |
| Admin | admin@hiretrack.demo | Demo@123 |

## How to run

### 1. Database (MySQL)
```sql
CREATE DATABASE hiretrack_ai;
```
Optional reference scripts: `database/schema.sql`, `database/seed-data.sql`.
Hibernate also auto-creates tables (`ddl-auto=update`) and the seeder inserts
demo users/jobs/applications/walk-ins/questions on first run.

### 2. Backend (Spring Boot)
```bash
cd backend
# Windows PowerShell: $env:DB_PASSWORD="your-mysql-password"
export DB_PASSWORD=your-mysql-password
# Optional, for real Spring AI answers:
export OPENAI_API_KEY=your-key
mvn spring-boot:run
```
Backend: http://localhost:8080 · Health: http://localhost:8080/api/health

### 3. Frontend (React.js)
```bash
cd frontend
npm install
npm run dev
```
Frontend: http://localhost:5174 (demo mode works even without the backend)

### 4. Selenium automation
```bash
cd qa-automation
mvn test                 # frontend must be running
mvn test -Dheadless=true
```

### 5. API testing
```bash
cd api-testing
mvn test                 # backend must be running on 8080
```
Postman: import `api-testing/HireTrack-AI.postman_collection.json`,
run **Login**, copy `token` into the collection variable, run the rest.

## API endpoints

| Method | Endpoint | Description | Auth |
|---|---|---|---|
| GET | `/api/health` | Health check | No |
| POST | `/api/auth/register` | Register (Candidate/Recruiter/Admin) | No |
| POST | `/api/auth/login` | Login, returns JWT | No |
| GET | `/api/auth/profile` | Current user profile | Yes |
| GET | `/api/jobs?q=&location=&page=&size=&sortBy=&direction=` | Search/filter/sort/paginate jobs | Yes |
| POST/PUT/DELETE | `/api/jobs`, `/api/jobs/{id}` | Job CRUD (delete: Recruiter/Admin) | Yes |
| GET | `/api/applications/pipeline` | Kanban pipeline data | Yes |
| POST | `/api/applications` | Track a job application | Yes |
| PATCH | `/api/applications/{id}/stage` | Move stage (audit logged) | Yes |
| POST | `/api/skill-match` | Resume skill-match % | Yes |
| POST | `/api/ai/chat` | AI career assistant (Spring AI / fallback) | Yes |
| GET | `/api/mock-tests/questions?category=&limit=` | Mock questions (answers hidden) | Yes |
| POST | `/api/mock-tests/submit` | Submit answers, get score + explanations | Yes |
| GET/POST | `/api/walkins`, `/api/walkins/upcoming` | Walk-in drives | Yes |
| GET | `/api/dashboard`, `/api/reports`, `/api/search?q=` | Metrics, reports, global search | Yes |

## Testing strategy

- **Manual:** 74 test cases in `manual-testing/` (CSV + Markdown) — functional,
  smoke, regression, negative; test plan, RTM, bug template + 3 sample bugs, STLC summary.
- **UI Automation:** Selenium WebDriver + Java + TestNG, Page Object Model,
  `data-testid` locators, explicit waits, `@DataProvider` data-driven tests —
  login (all roles), dashboard, add job, pipeline move, skill match, chatbot,
  mock test, search/filter.
- **API Testing:** REST Assured suite (auth/JWT, jobs pagination/search,
  application stage flow, skill match, chatbot mode, dashboard/reports,
  mock answers hidden) + Postman collection with environment variables.
- **Honest verification note:** the React frontend build and the skill-match /
  AI-fallback logic were executed and verified during development. Run the
  backend, Selenium and REST Assured suites once on a machine with JDK 17 +
  Maven + MySQL using the steps above.

## Interview questions this project prepares you for

1. **Explain your project in 2 minutes.** — Use the script below.
2. **How does JWT authentication work here?** — Login verifies PBKDF2-hashed password,
   server issues header.payload.signature signed with HMAC-SHA256; frontend sends
   `Authorization: Bearer <token>`; an interceptor validates signature + expiry on `/api/**`.
3. **Why layered architecture?** — Controller handles HTTP, service holds business logic
   (skill match, stage audit), repository handles Hibernate/JPA persistence; easy to test/maintain.
4. **How does skill matching work?** — Normalise skills to lowercase, map aliases
   (ReactJS→React.js, Core Java→Java), use Java Collections/Streams to compute
   matched/missing and match %, with learning suggestions per missing skill.
5. **Spring AI vs fallback — why both?** — With an API key, Spring AI ChatClient answers;
   without it, a rule-based assistant answers and the UI labels the mode honestly,
   so demos never break and users are never misled.
6. **Hibernate/JPA concepts used?** — `@Entity`, `@Id @GeneratedValue`, `JpaRepository`,
   derived queries, JPQL search query, pagination with `Pageable`.
7. **REST API design?** — Resource URLs, correct HTTP methods/status codes
   (201 create, 400 validation, 401 unauthorized, 404 not found), DTOs, global exception handler.
8. **How did you test this project?** — 74 manual cases + RTM, Selenium POM automation,
   REST Assured API tests, Postman collection; smoke/regression suites in TestNG.
9. **Page Object Model benefits?** — Locators/actions in page classes, tests stay readable;
   UI change = fix one page class, not every test.
10. **Explicit vs implicit waits?** — Explicit WebDriverWait with ExpectedConditions
    waits for a specific condition; more reliable than Thread.sleep/implicit waits.
11. **Data-driven testing example?** — `@DataProvider` feeds 3 demo-role logins,
    multiple job locations and chatbot questions into single test methods.
12. **Severity vs priority example from this project?** — Pipeline duplicate-card bug:
    High severity (data wrong) and High priority; timer-after-submit bug: Low severity.
13. **SQL used in reports?** — GROUP BY stage/location aggregation, JOIN applications
    with jobs, AVG(match_score), upcoming walk-ins with date filter.
14. **How are passwords stored?** — Never plain text; PBKDF2 with random salt and
    65,536 iterations, stored as iterations:salt:hash.
15. **What would you add next?** — Email follow-up reminders, resume PDF parsing for
    auto skill extraction, interview calendar, admin analytics.

## 2-minute project explanation (speak this in interviews)

> "My project is HireTrack AI, an AI-powered job readiness and application tracker
> for freshers. I built it because, as a 2026 fresher applying for Java Full Stack
> and QA roles, I needed one place to track applications, walk-in drives and skill gaps.
>
> The backend is Spring Boot with Hibernate and MySQL, using layered architecture —
> controller, service and repository — with JWT login and Candidate, Recruiter and
> Admin roles. The frontend is React.js with JavaScript and CSS: dashboard, jobs,
> a Kanban application pipeline, walk-in tracker and reports with CSV export.
>
> Two features I am proud of: first, the resume skill-match engine, which normalises
> skill aliases like ReactJS and Core Java using Java Collections and Streams and
> gives a match percentage with learning suggestions. Second, the AI career assistant
> built with Spring AI, which helps with interview preparation and cover letters,
> with an honest built-in fallback so it works even without an API key.
>
> As a QA-focused fresher, I tested it thoroughly: 74 manual test cases with RTM,
> Selenium automation with Java, TestNG and Page Object Model, and API testing with
> REST Assured and Postman. This project shows both my development and testing skills."

## Resume bullets (truthful, ready to paste)

**HireTrack AI — AI-Powered Job Readiness & Application Tracker**
*Java, Spring Boot, Spring AI, Hibernate, MySQL, React.js, Selenium, TestNG, REST Assured*
- Built a full-stack job tracker with JWT login, role-based access (Candidate/Recruiter/Admin),
  Kanban application pipeline, walk-in drive tracker and reports with CSV export.
- Developed a resume skill-match engine using Java Collections/Streams with skill-alias
  normalisation, match percentage and learning suggestions.
- Integrated a Spring AI career-assistant chatbot for interview prep and cover letters,
  with a clearly-labelled built-in fallback for offline demo mode.
- Added a mock-test module (36 questions: Java, Spring Boot, Selenium, Manual Testing,
  SQL, Aptitude) with timer, scoring, explanations and attempt history.
- Tested with 74 manual test cases + RTM, Selenium WebDriver/TestNG Page Object Model
  automation (data-driven), and REST Assured + Postman API testing.

## Project structure

```
hiretrack-ai/
├── backend/          Spring Boot + Hibernate + MySQL + Spring AI + JWT
├── frontend/         React.js + JavaScript + HTML/CSS
├── database/         schema.sql, seed-data.sql
├── qa-automation/    Selenium WebDriver + Java + TestNG (POM)
├── api-testing/      REST Assured suite + Postman collection
└── manual-testing/   Test plan, 74 test cases, RTM, bug reports, STLC
```

## Author

**Hari Gowri Gari** — B.Tech Artificial Intelligence and Data Science (2026),
Java Full Stack + QA Automation fresher.
Portfolio: https://muse.ai/s/hari-gowri-gari-portfolio-xdo6xpnoxdxuvpxx/RtADafvuPTCScb10GLIaJsm4_KRmrc7YSrScKO2Q4-w ·
LinkedIn: https://www.linkedin.com/in/gowrigarihari3032/ ·
GitHub: https://github.com/hari3032
