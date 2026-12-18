package com.hari.hiretrack.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Common Page Object helpers with explicit waits (no Thread.sleep). */
public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected WebElement visible(String testId) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='" + testId + "']")));
    }

    protected void click(String testId) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='" + testId + "']"))).click();
    }

    protected void type(String testId, String text) {
        WebElement el = visible(testId);
        el.clear();
        el.sendKeys(text);
    }

    protected boolean isDisplayed(String testId) {
        try { return visible(testId).isDisplayed(); }
        catch (Exception ex) { return false; }
    }

    public void goTo(String navTestId) { click(navTestId); }
}

