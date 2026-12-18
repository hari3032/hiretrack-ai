# HireTrack AI - Manual Test Cases

Total test cases: **74** (functional, smoke, sanity/regression and negative).

| ID | Module | Type | Title | Steps | Expected Result | Priority | Status |
|---|---|---|---|---|---|---|---|
| HT-TC-001 | Authentication | Smoke | Login with valid demo candidate | Open app, enter candidate@hiretrack.demo / Demo@123, click Login | Dashboard loads with candidate name and role | High | Not Executed |
| HT-TC-002 | Authentication | Functional | Login as Recruiter role | Login with recruiter demo account | Dashboard loads; Delete job option visible on Jobs page | Medium | Not Executed |
| HT-TC-003 | Authentication | Functional | Login as Admin role | Login with admin demo account | Dashboard loads with ADMIN role shown | Medium | Not Executed |
| HT-TC-004 | Authentication | Negative | Login with wrong password | Enter valid email and wrong password | Error shown; dashboard does not load | Medium | Not Executed |
| HT-TC-005 | Authentication | Negative | Login with unregistered email | Enter unknown email and any password | Invalid email or password error | Medium | Not Executed |
| HT-TC-006 | Authentication | Functional | Register new candidate | Switch to Register, fill name/email/password/role/skills, submit | Account created and dashboard loads | Medium | Not Executed |
| HT-TC-007 | Authentication | Negative | Register with existing email | Register again with candidate demo email | Email already registered error (backend mode) | Medium | Not Executed |
| HT-TC-008 | Authentication | Negative | Register with short password | Password less than 6 characters | Validation error for password length | Medium | Not Executed |
| HT-TC-009 | Authentication | Functional | Logout | Click Logout in sidebar | Returned to login page; protected pages not accessible | Medium | Not Executed |
| HT-TC-010 | Authentication | Regression | Session persists on refresh | Login, refresh browser | User stays logged in via stored JWT | Medium | Not Executed |
| HT-TC-011 | Dashboard | Smoke | Dashboard metrics load | Login and open Dashboard | Total applications, conversion, avg match, walk-ins, jobs shown | High | Not Executed |
| HT-TC-012 | Dashboard | Functional | Stage chart counts | Compare stage bars with pipeline counts | Counts match pipeline cards per stage | Medium | Not Executed |
| HT-TC-013 | Dashboard | Functional | Weekly trend | Check weekly trend bars | 7 day bars with counts displayed | Medium | Not Executed |
| HT-TC-014 | Dashboard | Functional | Upcoming walk-ins list | View dashboard upcoming section | Nearest walk-ins sorted by date | Medium | Not Executed |
| HT-TC-015 | Dashboard | Regression | Recent activity feed | Perform an action, open Dashboard | Latest action appears in activity feed | Medium | Not Executed |
| HT-TC-016 | Jobs | Smoke | Jobs list loads | Open Jobs page | Job cards with company, role, location, salary, match % | High | Not Executed |
| HT-TC-017 | Jobs | Functional | Search by company | Search 'TechNova' | Only matching job(s) shown | Medium | Not Executed |
| HT-TC-018 | Jobs | Functional | Search by skill | Search 'Selenium' | Jobs requiring Selenium shown | Medium | Not Executed |
| HT-TC-019 | Jobs | Functional | Filter by location Hyderabad | Select Hyderabad filter | Only Hyderabad jobs shown | Medium | Not Executed |
| HT-TC-020 | Jobs | Functional | Filter by Remote India | Select Remote India | Only remote jobs shown | Medium | Not Executed |
| HT-TC-021 | Jobs | Functional | Sort by salary | Select Sort: salary | Highest salary jobs first | Medium | Not Executed |
| HT-TC-022 | Jobs | Functional | Sort by deadline | Select Sort: deadline | Nearest deadline first | Medium | Not Executed |
| HT-TC-023 | Jobs | Functional | Pagination next/previous | Click Next then Previous | Page changes and returns correctly | Medium | Not Executed |
| HT-TC-024 | Jobs | Functional | Add new job | Add Job form with valid data, Save | Job appears in list and is searchable | Medium | Not Executed |
| HT-TC-025 | Jobs | Negative | Add job with empty company | Submit form without company | Validation prevents save | Medium | Not Executed |
| HT-TC-026 | Jobs | Functional | Save job to pipeline | Click Save on a job card | Job appears in SAVED pipeline column | Medium | Not Executed |
| HT-TC-027 | Jobs | Functional | Mark job applied | Click Mark Applied | Job appears in APPLIED column with today's date | Medium | Not Executed |
| HT-TC-028 | Jobs | Negative | Track same job twice | Click Mark Applied again on tracked job | Already in pipeline message | Medium | Not Executed |
| HT-TC-029 | Jobs | Functional | Delete job as Recruiter | Login recruiter, delete a job | Job removed from list | Medium | Not Executed |
| HT-TC-030 | Jobs | Negative | Candidate cannot delete job | Login candidate, check job cards | No Delete button for Candidate role | Medium | Not Executed |
| HT-TC-031 | Pipeline | Smoke | Pipeline board loads | Open Pipeline | 7 stage columns with counts | High | Not Executed |
| HT-TC-032 | Pipeline | Functional | Move card forward | Click Move to next stage on a card | Card moves to next column; total count unchanged | Medium | Not Executed |
| HT-TC-033 | Pipeline | Functional | Move card back | Click Back on a card | Card returns to previous column | Medium | Not Executed |
| HT-TC-034 | Pipeline | Functional | Mark rejected | Click Rejected on a card | Card moves to REJECTED column | Medium | Not Executed |
| HT-TC-035 | Pipeline | Functional | Remove application | Click Remove | Card removed from board | Medium | Not Executed |
| HT-TC-036 | Pipeline | Regression | Match score shown on card | View pipeline cards | Each card shows match % badge | Medium | Not Executed |
| HT-TC-037 | Skill Match | Smoke | Compute skill match | Enter skills, click Compute Match | Match % with matched/missing skills shown | High | Not Executed |
| HT-TC-038 | Skill Match | Functional | Alias matching ReactJS | Candidate 'ReactJS', job 'React.js' | Counted as matched | Medium | Not Executed |
| HT-TC-039 | Skill Match | Functional | Alias matching Core Java | Candidate 'Core Java', job 'Java' | Counted as matched | Medium | Not Executed |
| HT-TC-040 | Skill Match | Functional | Missing skill suggestions | Job needs Hibernate not in candidate skills | Hibernate listed missing with learning tip | Medium | Not Executed |
| HT-TC-041 | Skill Match | Functional | Load skills from tracked job | Select a job from dropdown | Job skills auto-filled | Medium | Not Executed |
| HT-TC-042 | Skill Match | Negative | Empty job skills | Clear job skills, compute | 0% with guidance message | Medium | Not Executed |
| HT-TC-043 | Skill Match | Regression | Perfect match | Same skills both sides | 100% and strong-match suggestion | Medium | Not Executed |
| HT-TC-044 | AI Assistant | Smoke | Chatbot greeting | Open AI Assistant | Greeting with suggested questions shown | High | Not Executed |
| HT-TC-045 | AI Assistant | Functional | Java interview prep | Ask 'Prepare me for a Java interview' | Structured Java topics returned | Medium | Not Executed |
| HT-TC-046 | AI Assistant | Functional | Spring Boot prep | Ask Spring Boot questions | Annotations/REST/JWT topics returned | Medium | Not Executed |
| HT-TC-047 | AI Assistant | Functional | Selenium prep | Ask Selenium automation prep | Locators/waits/POM topics returned | Medium | Not Executed |
| HT-TC-048 | AI Assistant | Functional | Cover letter draft | Click cover letter quick action | Personalised draft returned | Medium | Not Executed |
| HT-TC-049 | AI Assistant | Functional | 7-day plan | Ask for 7-day preparation plan | Day-wise plan returned | Medium | Not Executed |
| HT-TC-050 | AI Assistant | Functional | Mode label shown | Check any AI reply | Spring AI or Built-in assistant label visible | Medium | Not Executed |
| HT-TC-051 | AI Assistant | Negative | Empty message send | Click Send with empty input | No empty message added | Medium | Not Executed |
| HT-TC-052 | Mock Tests | Smoke | Start mock test | Select All, Start | 10 questions with timer shown | High | Not Executed |
| HT-TC-053 | Mock Tests | Functional | Category filter Core Java | Start Core Java test | Only Core Java questions | Medium | Not Executed |
| HT-TC-054 | Mock Tests | Functional | Timer counts down | Watch timer for 5 seconds | Time decreases each second | Medium | Not Executed |
| HT-TC-055 | Mock Tests | Functional | Submit with all correct | Answer correctly, submit | 100% score with explanations | Medium | Not Executed |
| HT-TC-056 | Mock Tests | Functional | Submit with wrong answers | Answer wrongly, submit | Correct answers and explanations shown | Medium | Not Executed |
| HT-TC-057 | Mock Tests | Regression | Attempt history saved | Complete a test, check history | Attempt listed with date/category/score | Medium | Not Executed |
| HT-TC-058 | Mock Tests | Negative | Submit without answering | Start and submit immediately | Score 0% with correct answers shown | Medium | Not Executed |
| HT-TC-059 | Walk-ins | Smoke | Walk-ins list loads | Open Walk-ins | Drive cards with date/city/venue | High | Not Executed |
| HT-TC-060 | Walk-ins | Functional | Upcoming only filter | Toggle upcoming only | Past drives hidden | Medium | Not Executed |
| HT-TC-061 | Walk-ins | Functional | Filter by city | Select Bangalore | Only Bangalore drives | Medium | Not Executed |
| HT-TC-062 | Walk-ins | Functional | Documents checklist | Tick document checkboxes | Checkboxes toggle correctly | Medium | Not Executed |
| HT-TC-063 | Walk-ins | Functional | Add walk-in drive | Add form with valid data, Save | Drive appears in list | Medium | Not Executed |
| HT-TC-064 | Walk-ins | Negative | Add walk-in empty company | Submit without company | Validation prevents save | Medium | Not Executed |
| HT-TC-065 | Reports | Smoke | Reports page loads | Open Reports | Funnel, location-wise, role-wise stats | High | Not Executed |
| HT-TC-066 | Reports | Functional | Funnel counts match pipeline | Compare funnel with pipeline | Counts match per stage | Medium | Not Executed |
| HT-TC-067 | Reports | Functional | CSV export | Click Export CSV | CSV downloads with application rows | Medium | Not Executed |
| HT-TC-068 | Reports | Regression | Average match score | Check average match stat | Matches manual average of pipeline scores | Medium | Not Executed |
| HT-TC-069 | Global | Smoke | Global search jobs | Type 'Java' in global search | Matching jobs/walk-ins dropdown | High | Not Executed |
| HT-TC-070 | Global | Functional | Global search navigation | Click a search result | Navigates to Jobs/Walk-ins page | Medium | Not Executed |
| HT-TC-071 | Global | Functional | Responsive mobile layout | Resize to mobile width | Sidebar collapses, content readable | Medium | Not Executed |
| HT-TC-072 | Global | Regression | Demo mode banner offline | Stop backend, login demo | Demo banner clearly shown with seed data | Medium | Not Executed |
| HT-TC-073 | API | Functional | Protected API without token | GET /api/jobs without Authorization | 401 Unauthorized | Medium | Not Executed |
| HT-TC-074 | API | Functional | Skill match API | POST /api/skill-match valid body | 200 with matchPercent and missingSkills | Medium | Not Executed |
