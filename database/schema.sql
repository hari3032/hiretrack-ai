-- HireTrack AI - MySQL schema (Hibernate can also auto-create via ddl-auto=update)
CREATE DATABASE IF NOT EXISTS hiretrack_ai;
USE hiretrack_ai;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  password_hash VARCHAR(500) NOT NULL, -- PBKDF2 hash, never plain text
  role VARCHAR(30) NOT NULL,
  location VARCHAR(255),
  skills VARCHAR(1000),
  created_at DATETIME
);
CREATE TABLE IF NOT EXISTS jobs (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  company VARCHAR(255) NOT NULL, title VARCHAR(255) NOT NULL, location VARCHAR(255) NOT NULL,
  experience VARCHAR(100), salary_min_lpa DOUBLE, salary_max_lpa DOUBLE,
  skills_required VARCHAR(1000), deadline DATE, source_link VARCHAR(500),
  description VARCHAR(2000), posted_by VARCHAR(255), created_at DATETIME
);
CREATE TABLE IF NOT EXISTS applications (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  job_id BIGINT NOT NULL, candidate_email VARCHAR(255) NOT NULL,
  stage VARCHAR(30) NOT NULL, applied_date DATE, follow_up_date DATE,
  notes VARCHAR(2000), match_score INT, created_at DATETIME, updated_at DATETIME,
  CONSTRAINT fk_application_job FOREIGN KEY (job_id) REFERENCES jobs(id)
);
CREATE TABLE IF NOT EXISTS walk_in_drives (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  company VARCHAR(255) NOT NULL, role VARCHAR(255) NOT NULL, drive_date DATE,
  reporting_time VARCHAR(50), city VARCHAR(255) NOT NULL, venue VARCHAR(1000),
  eligibility VARCHAR(1000), documents VARCHAR(1000), status VARCHAR(50), created_at DATETIME
);
CREATE TABLE IF NOT EXISTS mock_questions (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  category VARCHAR(100) NOT NULL, question VARCHAR(1000) NOT NULL,
  option_a VARCHAR(500), option_b VARCHAR(500), option_c VARCHAR(500), option_d VARCHAR(500),
  correct_option VARCHAR(5), explanation VARCHAR(1000)
);
CREATE TABLE IF NOT EXISTS mock_attempts (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  candidate_email VARCHAR(255) NOT NULL, category VARCHAR(100),
  total_questions INT, correct_answers INT, score_percent INT,
  time_taken_seconds INT, attempted_at DATETIME
);
CREATE TABLE IF NOT EXISTS audit_logs (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  actor_email VARCHAR(255), action VARCHAR(100), entity_type VARCHAR(100),
  entity_id BIGINT, details VARCHAR(1000), created_at DATETIME
);

-- Useful report queries (SQL skills demonstration):
-- Applications by stage:
-- SELECT stage, COUNT(*) FROM applications GROUP BY stage;
-- Location-wise applications (join):
-- SELECT j.location, COUNT(*) FROM applications a JOIN jobs j ON j.id = a.job_id GROUP BY j.location;
-- Average skill-match score:
-- SELECT AVG(match_score) FROM applications WHERE match_score IS NOT NULL;
-- Upcoming walk-ins:
-- SELECT * FROM walk_in_drives WHERE drive_date >= CURDATE() ORDER BY drive_date;
