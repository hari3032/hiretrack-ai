package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.JobsPage;
import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** Add-job tests with data-driven locations from the Indian market. */
public class JobTest extends BaseTest {

    @DataProvider(name = "jobs")
    public Object[][] jobs() {
        return new Object[][]{
                {"SeleniumWorks", "Java Developer", "Bangalore", "Core Java, Spring Boot, MySQL"},
                {"TestFirst Labs", "QA Automation Engineer", "Hyderabad", "Selenium, TestNG, Java"}
        };
    }

    @Test(dataProvider = "jobs", groups = {"regression"})
    public void addJob(String company, String title, String location, String skills) {
        new LoginPage(driver).loginAsDemoCandidate();
        JobsPage jobsPage = new JobsPage(driver);
        jobsPage.open();
        Assert.assertTrue(jobsPage.isLoaded());
        jobsPage.addJob(company, title, location, skills);
        jobsPage.search(company);
        Assert.assertTrue(jobsPage.pageText().contains(company),
                "Newly added job should be searchable: " + company);
    }
}

