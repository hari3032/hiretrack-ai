package com.hari.hiretrack.config;

import com.hari.hiretrack.entity.*;
import com.hari.hiretrack.repository.*;
import com.hari.hiretrack.security.PasswordHasher;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

/**
 * Demo data seeder. Runs only when the users table is empty.
 * Demo password for all seeded accounts: Demo@123 (stored PBKDF2-hashed).
 * Company names are fictional sample data for demonstration.
 */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(UserRepository users, JobRepository jobs,
                           JobApplicationRepository applications,
                           WalkInDriveRepository drives,
                           MockQuestionRepository questions) {
        return args -> {
            if (users.count() > 0) return;
            String hash = PasswordHasher.hash("Demo@123");
            users.saveAll(List.of(
                new User("Demo Candidate", "candidate@hiretrack.demo", hash, Role.CANDIDATE,
                        "Bommanahalli, Bengaluru",
                        "Core Java, Spring Boot, Hibernate, MySQL, React.js, JavaScript, HTML, CSS, Selenium, TestNG, Manual Testing, Postman, REST Assured, Spring AI, JWT, Git"),
                new User("Demo Recruiter", "recruiter@hiretrack.demo", hash, Role.RECRUITER,
                        "Hyderabad", "Recruitment, Screening"),
                new User("Demo Admin", "admin@hiretrack.demo", hash, Role.ADMIN,
                        "Bengaluru", "Administration")));

            List<Job> jobList = jobs.saveAll(List.of(
                new Job("TechNova Solutions", "Java Full Stack Developer - Fresher", "Bangalore", "0-1 years", 3.5, 5.0,
                        "Core Java, Spring Boot, Hibernate, MySQL, React.js, REST APIs",
                        LocalDate.now().plusDays(12), "https://example.com/jobs/technova-java",
                        "Build REST APIs with Spring Boot and React screens. Immediate joiners preferred.", "recruiter@hiretrack.demo"),
                new Job("QualityEdge Labs", "Automation Test Engineer - Fresher", "Hyderabad", "0-2 years", 3.0, 4.5,
                        "Selenium, Java, TestNG, Manual Testing, Postman",
                        LocalDate.now().plusDays(9), "https://example.com/jobs/qualityedge-qa",
                        "Write Selenium automation with Page Object Model and manual test cases.", "recruiter@hiretrack.demo"),
                new Job("CloudServe India", "Software Developer Trainee", "Chennai", "0-1 years", 2.8, 4.0,
                        "Core Java, SQL, HTML, CSS, JavaScript",
                        LocalDate.now().plusDays(15), "https://example.com/jobs/cloudserve-trainee",
                        "Graduate trainee programme with Java and web fundamentals.", "recruiter@hiretrack.demo"),
                new Job("DataWorks AP", "Junior QA Engineer", "Vijayawada", "0-1 years", 2.5, 3.5,
                        "Manual Testing, SQL, Jira, API Testing, Postman",
                        LocalDate.now().plusDays(7), "https://example.com/jobs/dataworks-qa",
                        "Functional and API testing for web applications.", "recruiter@hiretrack.demo"),
                new Job("FinBridge Systems", "Spring Boot Developer", "Remote India", "0-2 years", 4.0, 6.0,
                        "Spring Boot, Spring AI, Hibernate, MySQL, REST APIs, JWT",
                        LocalDate.now().plusDays(20), "https://example.com/jobs/finbridge-spring",
                        "Backend APIs with Spring AI features. Remote across India.", "recruiter@hiretrack.demo"),
                new Job("HealthSoft Technologies", "Manual Tester - Fresher", "Visakhapatnam", "0-1 years", 2.5, 3.2,
                        "Manual Testing, STLC, Bug Life Cycle, SQL",
                        LocalDate.now().plusDays(6), "https://example.com/jobs/healthsoft-manual",
                        "Test case design and defect tracking for healthcare web app.", "recruiter@hiretrack.demo"),
                new Job("EduSpark Learning", "React + Java Developer", "Bangalore", "0-1 years", 3.2, 4.8,
                        "React.js, JavaScript, Core Java, Spring Boot, MySQL",
                        LocalDate.now().plusDays(11), "https://example.com/jobs/eduspark-fullstack",
                        "Full stack features for a learning platform.", "recruiter@hiretrack.demo"),
                new Job("RetailIQ", "QA Automation Engineer", "Hyderabad", "0-2 years", 3.5, 5.5,
                        "Selenium, TestNG, REST Assured, Java, Maven",
                        LocalDate.now().plusDays(14), "https://example.com/jobs/retailiq-qa",
                        "UI and API automation for e-commerce platform.", "recruiter@hiretrack.demo")));

            String candidate = "candidate@hiretrack.demo";
            applications.saveAll(List.of(
                new JobApplication(jobList.get(0).getId(), candidate, Stage.TECHNICAL,
                        LocalDate.now().minusDays(6), LocalDate.now().plusDays(2), "Technical round scheduled. Revise Spring Boot + SQL joins.", 92),
                new JobApplication(jobList.get(1).getId(), candidate, Stage.SCREENING,
                        LocalDate.now().minusDays(4), LocalDate.now().plusDays(3), "HR screening call done. Prepare Selenium POM explanation.", 88),
                new JobApplication(jobList.get(4).getId(), candidate, Stage.APPLIED,
                        LocalDate.now().minusDays(2), LocalDate.now().plusDays(5), "Applied via careers page. Follow up in 5 days.", 85),
                new JobApplication(jobList.get(3).getId(), candidate, Stage.APPLIED,
                        LocalDate.now().minusDays(1), LocalDate.now().plusDays(6), "Applied. Location Vijayawada, willing to relocate.", 76),
                new JobApplication(jobList.get(6).getId(), candidate, Stage.SAVED,
                        null, LocalDate.now().plusDays(1), "Saved - apply after updating resume bullets.", 90),
                new JobApplication(jobList.get(2).getId(), candidate, Stage.HR,
                        LocalDate.now().minusDays(10), LocalDate.now().plusDays(1), "HR round done. Awaiting offer discussion.", 74)));

            drives.saveAll(List.of(
                new WalkInDrive("TechNova Solutions", "Java Developer Trainee", LocalDate.now().plusDays(3),
                        "9:30 AM", "Bangalore", "TechNova Campus, Electronic City, Bengaluru",
                        "B.Tech 2024/2025/2026, 0-1 years, Core Java basics",
                        "Resume x5, Aadhaar copy, passport photos, academic certificates", "UPCOMING"),
                new WalkInDrive("QualityEdge Labs", "QA Fresher", LocalDate.now().plusDays(5),
                        "10:00 AM", "Hyderabad", "QualityEdge Office, HITEC City, Hyderabad",
                        "Any graduate 2024-2026, manual testing knowledge",
                        "Resume, ID proof, certificates", "UPCOMING"),
                new WalkInDrive("DataWorks AP", "Junior QA Engineer", LocalDate.now().plusDays(8),
                        "9:00 AM", "Vijayawada", "DataWorks, MG Road, Vijayawada",
                        "B.Tech/B.Sc Computers, SQL basics",
                        "Resume x3, Aadhaar copy, photos", "UPCOMING"),
                new WalkInDrive("CloudServe India", "Software Trainee", LocalDate.now().plusDays(10),
                        "9:30 AM", "Chennai", "CloudServe, OMR, Chennai",
                        "B.Tech 2025/2026, aptitude + Java basics",
                        "Resume, certificates, ID proof", "UPCOMING")));

            String[][] bank = {
            new String[]{"Core Java","Which keyword is used to inherit a class in Java?","implements","extends","inherits","super","B","A class extends another class; implements is for interfaces."},
            new String[]{"Core Java","What is the default value of an int instance variable?","null","0","1","undefined","B","Numeric primitive fields default to 0."},
            new String[]{"Core Java","Which collection does not allow duplicate elements?","ArrayList","LinkedList","HashSet","Vector","C","Set implementations store unique elements."},
            new String[]{"Core Java","String objects in Java are:","Mutable","Immutable","Primitive","Static","B","String is immutable; operations create new objects."},
            new String[]{"Core Java","Which method is the entry point of a Java program?","start()","run()","main()","init()","C","public static void main(String[] args) is the entry point."},
            new String[]{"Core Java","Which exception is unchecked?","IOException","SQLException","NullPointerException","ClassNotFoundException","C","NullPointerException extends RuntimeException."},
            new String[]{"Spring Boot","@RestController is a combination of:","@Controller + @ResponseBody","@Service + @Repository","@Component + @Bean","@Entity + @Table","A","@RestController = @Controller + @ResponseBody."},
            new String[]{"Spring Boot","Which annotation injects a dependency?","@Inject only","@Autowired","@Value only","@Bean only","B","@Autowired performs dependency injection by type."},
            new String[]{"Spring Boot","Spring Boot embedded server by default is:","Jetty","Undertow","Tomcat","WebLogic","C","spring-boot-starter-web brings embedded Apache Tomcat."},
            new String[]{"Spring Boot","Which file holds Spring Boot configuration?","web.xml","application.properties","pom.xml","beans.xml","B","application.properties / application.yml."},
            new String[]{"Spring Boot","HTTP status for successful resource creation is:","200","201","204","301","B","201 Created."},
            new String[]{"Spring Boot","Hibernate is used for:","ORM mapping objects to tables","Writing HTML","Compiling Java","Sending email","A","Hibernate is an ORM framework."},
            new String[]{"Selenium","Which locator is generally fastest and most reliable?","XPath","CSS selector","ID","Link text","C","ID is unique and fast when available."},
            new String[]{"Selenium","Explicit wait in Selenium uses:","Thread.sleep","WebDriverWait with ExpectedConditions","ImplicitlyWait only","FluentWait only","B","WebDriverWait + ExpectedConditions is explicit wait."},
            new String[]{"Selenium","POM in Selenium stands for:","Page Object Model","Project Object Method","Page Order Management","Program Object Model","A","Page Object Model separates page locators/actions from tests."},
            new String[]{"Selenium","Which TestNG annotation supplies data-driven test data?","@BeforeMethod","@DataProvider","@Parameters only","@Factory only","B","@DataProvider feeds multiple data rows to a test."},
            new String[]{"Selenium","To handle a browser alert you use:","driver.switchTo().alert()","driver.navigate().alert()","driver.alert()","driver.switchTo().frame()","A","switchTo().alert() then accept/dismiss."},
            new String[]{"Selenium","Which method clicks an element?","element.press()","element.click()","element.tap()","element.submit() only","B","WebElement.click() clicks the element."},
            new String[]{"Manual Testing","STLC stands for:","Software Testing Life Cycle","System Test Logic Cycle","Software Test Level Code","Standard Testing Life Code","A","Software Testing Life Cycle."},
            new String[]{"Manual Testing","Smoke testing is done to check:","Every minor feature","Basic critical functionality works","Only UI colours","Database backup","B","Smoke testing verifies the build is stable for further testing."},
            new String[]{"Manual Testing","Bug life cycle correct order is:","Closed -> New -> Fixed","New -> Assigned -> Open -> Fixed -> Retest -> Closed","Fixed -> New -> Closed","Open -> Closed -> New","B","Standard bug life cycle flow."},
            new String[]{"Manual Testing","Severity means:","Business urgency to fix","Impact of the defect on the application","Who reported the bug","Time to fix only","B","Severity = impact; Priority = urgency."},
            new String[]{"Manual Testing","Regression testing ensures:","New code did not break existing features","Only new features work","Performance is high","UI is colourful","A","Regression checks existing functionality after changes."},
            new String[]{"Manual Testing","RTM stands for:","Requirement Traceability Matrix","Regression Test Method","Release Test Management","Requirement Test Model","A","RTM maps requirements to test cases."},
            new String[]{"SQL","Which clause filters groups after GROUP BY?","WHERE","HAVING","ORDER BY","LIMIT","B","HAVING filters aggregated groups."},
            new String[]{"SQL","INNER JOIN returns:","All left rows","Matching rows from both tables","All right rows","Cross product","B","Inner join returns only matching rows."},
            new String[]{"SQL","Which function counts rows?","SUM()","COUNT()","AVG()","MAX()","B","COUNT() returns number of rows."},
            new String[]{"SQL","Primary key must be:","Nullable and duplicate","Unique and not null","Always text","Foreign key","B","Primary key uniquely identifies a row."},
            new String[]{"SQL","DELETE vs TRUNCATE:","Both drop table","TRUNCATE removes all rows faster and cannot use WHERE","DELETE removes table structure","No difference","B","TRUNCATE is DDL, removes all rows, no WHERE."},
            new String[]{"SQL","Which keyword removes duplicate rows in SELECT?","UNIQUE","DISTINCT","GROUP","ONLY","B","SELECT DISTINCT removes duplicates."},
            new String[]{"Aptitude","If a train travels 60 km in 45 minutes, its speed is:","60 km/h","75 km/h","80 km/h","90 km/h","C","60 / 0.75 = 80 km/h."},
            new String[]{"Aptitude","15% of 200 is:","20","25","30","35","C","0.15 x 200 = 30."},
            new String[]{"Aptitude","Next number: 2, 6, 12, 20, 30, ?","36","40","42","44","C","Differences increase by 2: +4,+6,+8,+10,+12 = 42."},
            new String[]{"Aptitude","A can do work in 10 days, B in 15 days. Together they finish in:","5 days","6 days","8 days","12 days","B","1/10+1/15=1/6, so 6 days."},
            new String[]{"Aptitude","If cost price is Rs.800 and selling price Rs.920, profit % is:","10%","12%","15%","20%","C","120/800 x 100 = 15%."},
            new String[]{"Aptitude","Odd one out: 3, 5, 7, 9, 11","3","7","9","11","C","9 is not a prime number."}
            };
            for (String[] q : bank) {
                questions.save(new MockQuestion(q[0], q[1], q[2], q[3], q[4], q[5], q[6], q[7]));
            }
            System.out.println("HireTrack AI demo data seeded. Demo login: candidate@hiretrack.demo / Demo@123");
        };
    }
}
