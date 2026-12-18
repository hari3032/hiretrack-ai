-- HireTrack AI seed data reference.
-- NOTE: The Spring Boot DataSeeder inserts demo users/jobs/applications/
-- walk-ins/questions automatically on first run (passwords PBKDF2-hashed at
-- runtime, demo password Demo@123). This file is a readable reference of the
-- sample jobs/walk-ins for SQL practice; user rows are intentionally not
-- inserted here so no plain-text password ever appears in SQL.
USE hiretrack_ai;

INSERT INTO jobs (company, title, location, experience, salary_min_lpa, salary_max_lpa, skills_required, deadline, description, posted_by)
VALUES
('TechNova Solutions','Java Full Stack Developer - Fresher','Bangalore','0-1 years',3.5,5.0,'Core Java, Spring Boot, Hibernate, MySQL, React.js, REST APIs', DATE_ADD(CURDATE(), INTERVAL 12 DAY),'Build REST APIs with Spring Boot and React screens.','recruiter@hiretrack.demo'),
('QualityEdge Labs','Automation Test Engineer - Fresher','Hyderabad','0-2 years',3.0,4.5,'Selenium, Java, TestNG, Manual Testing, Postman', DATE_ADD(CURDATE(), INTERVAL 9 DAY),'Selenium automation with POM and manual test cases.','recruiter@hiretrack.demo'),
('FinBridge Systems','Spring Boot Developer','Remote India','0-2 years',4.0,6.0,'Spring Boot, Spring AI, Hibernate, MySQL, REST APIs, JWT', DATE_ADD(CURDATE(), INTERVAL 20 DAY),'Backend APIs with Spring AI features.','recruiter@hiretrack.demo');

INSERT INTO walk_in_drives (company, role, drive_date, reporting_time, city, venue, eligibility, documents, status)
VALUES
('TechNova Solutions','Java Developer Trainee', DATE_ADD(CURDATE(), INTERVAL 3 DAY),'9:30 AM','Bangalore','TechNova Campus, Electronic City, Bengaluru','B.Tech 2024/2025/2026, 0-1 years','Resume x5, Aadhaar copy, passport photos, academic certificates','UPCOMING'),
('QualityEdge Labs','QA Fresher', DATE_ADD(CURDATE(), INTERVAL 5 DAY),'10:00 AM','Hyderabad','QualityEdge Office, HITEC City, Hyderabad','Any graduate 2024-2026, manual testing knowledge','Resume, ID proof, certificates','UPCOMING');
