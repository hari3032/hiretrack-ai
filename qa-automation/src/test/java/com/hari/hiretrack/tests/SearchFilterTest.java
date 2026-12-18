package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.JobsPage;
import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchFilterTest extends BaseTest {
    @Test(groups = {"regression"})
    public void searchAndLocationFilter() {
        new LoginPage(driver).loginAsDemoCandidate();
        JobsPage jobs = new JobsPage(driver);
        jobs.open();
        jobs.search("Selenium");
        Assert.assertTrue(jobs.jobCardCount() > 0, "Selenium search should return jobs");
        jobs.search("");
        jobs.filterByLocation("Hyderabad");
        Assert.assertTrue(jobs.pageText().contains("Hyderabad"));
    }
}

