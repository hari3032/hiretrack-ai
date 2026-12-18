package com.hari.hiretrack.pages;

import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) { super(driver); }

    public void login(String email, String password) {
        type("login-email", email);
        type("login-password", password);
        click("login-button");
    }

    public void loginAsDemoCandidate() {
        login("candidate@hiretrack.demo", "Demo@123");
    }

    public boolean isDashboardVisible() { return isDisplayed("dashboard-page"); }
}

