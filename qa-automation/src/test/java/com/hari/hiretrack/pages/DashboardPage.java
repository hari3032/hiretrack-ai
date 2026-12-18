package com.hari.hiretrack.pages;

import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    public DashboardPage(WebDriver driver) { super(driver); }
    public boolean isLoaded() { return isDisplayed("dashboard-page"); }
    public String pageText() { return visible("dashboard-page").getText(); }
}

