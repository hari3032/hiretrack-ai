package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.DashboardPage;
import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {
    @Test(groups = {"smoke"})
    public void dashboardShowsKeyMetrics() {
        new LoginPage(driver).loginAsDemoCandidate();
        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isLoaded());
        String text = dashboard.pageText();
        Assert.assertTrue(text.contains("Total applications"), text);
        Assert.assertTrue(text.contains("Interview conversion"), text);
        Assert.assertTrue(text.contains("Upcoming walk-ins"), text);
    }
}

