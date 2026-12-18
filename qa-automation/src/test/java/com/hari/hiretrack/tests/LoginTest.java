package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** Login tests, including data-driven demo-role logins. */
public class LoginTest extends BaseTest {

    @DataProvider(name = "demoUsers")
    public Object[][] demoUsers() {
        return new Object[][]{
                {"candidate@hiretrack.demo", "Demo@123"},
                {"recruiter@hiretrack.demo", "Demo@123"},
                {"admin@hiretrack.demo", "Demo@123"}
        };
    }

    @Test(dataProvider = "demoUsers", groups = {"smoke"})
    public void demoRoleLogin(String email, String password) {
        LoginPage login = new LoginPage(driver);
        login.login(email, password);
        Assert.assertTrue(login.isDashboardVisible(), "Dashboard should load after login: " + email);
    }

    @Test(groups = {"regression"})
    public void wrongPasswordShowsError() {
        LoginPage login = new LoginPage(driver);
        login.login("candidate@hiretrack.demo", "WrongPassword1");
        Assert.assertFalse(login.isDashboardVisible(), "Dashboard must not load with wrong password");
    }
}

