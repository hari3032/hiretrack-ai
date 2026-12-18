package com.hari.hiretrack.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class JobsPage extends BasePage {
    public JobsPage(WebDriver driver) { super(driver); }

    public void open() { goTo("nav-jobs"); }
    public boolean isLoaded() { return isDisplayed("jobs-page"); }

    public void addJob(String company, String title, String location, String skills) {
        click("add-job-button");
        type("job-company", company);
        type("job-title", title);
        new Select(visible("job-location")).selectByVisibleText(location);
        type("job-skills", skills);
        click("save-job");
    }

    public void search(String text) { type("search-input", text); }

    public void filterByLocation(String location) {
        new Select(visible("location-filter")).selectByVisibleText(location);
    }

    public int jobCardCount() {
        return driver.findElements(By.cssSelector("[data-testid='job-card']")).size();
    }

    public String pageText() { return visible("jobs-page").getText(); }
}

