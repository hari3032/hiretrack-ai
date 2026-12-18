# HireTrack AI - Selenium Automation (Java + TestNG)

UI automation for HireTrack AI using **Selenium WebDriver with Java, TestNG,
Page Object Model, explicit waits and data-driven testing (@DataProvider)**.

## Structure
- `pages/` - Page Objects (Login, Dashboard, Jobs, Pipeline, Skill Match, Chatbot, Mock Test)
- `tests/` - TestNG test classes (login, dashboard, add job, pipeline move,
  skill match, chatbot, mock test, search/filter)
- `utils/BaseTest.java` - Chrome setup/teardown
- Locators use stable `data-testid` attributes from the React frontend.

## Run
1. Start frontend: `cd ../frontend && npm install && npm run dev`
   (or `npm run build && npm run preview` - tests default to http://localhost:5174)
2. Run tests: `mvn test`
3. Headless: `mvn test -Dheadless=true`
4. Different URL: `mvn test -DbaseUrl=http://localhost:5174`

Demo login used by tests: candidate@hiretrack.demo / Demo@123
