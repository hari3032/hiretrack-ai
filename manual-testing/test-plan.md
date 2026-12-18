# HireTrack AI - Test Plan

## 1. Objective
Verify HireTrack AI (job readiness & application tracker) works correctly for
Candidate, Recruiter and Admin roles across UI, API and AI-assistant flows.

## 2. Scope
- In scope: Authentication/JWT, Dashboard, Jobs CRUD + search/filter/sort/pagination,
  Application Pipeline, Skill Match, AI Career Assistant (Spring AI + fallback),
  Mock Tests, Walk-in Tracker, Reports/CSV export, Global Search, REST APIs.
- Out of scope: real job-portal integrations, payment, email/SMS notifications.

## 3. Test types
Functional, Smoke, Sanity, Regression, Retesting, Exploratory, Negative,
API testing (Postman + REST Assured), UI automation (Selenium + TestNG).

## 4. Entry / Exit criteria
- Entry: frontend builds, backend starts with MySQL, demo data seeded.
- Exit: all smoke cases pass, no open Critical/High defects, regression suite green.

## 5. Test environment
- Frontend: React.js on http://localhost:5174
- Backend: Spring Boot on http://localhost:8080, MySQL hiretrack_ai
- Browsers: Chrome (primary), responsive check at mobile width
- Demo accounts: candidate/recruiter/admin @hiretrack.demo / Demo@123

## 6. Deliverables
Test plan, 74 test cases (CSV + Markdown), RTM, bug reports,
Selenium suite (qa-automation), REST Assured + Postman (api-testing).

## 7. Risks
- AI model key absent -> verify built-in fallback answers and mode label.
- Backend offline -> verify clearly-labelled demo mode with seed data.
