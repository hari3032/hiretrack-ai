package com.hari.hiretrack.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class MockTestPage extends BasePage {
    public MockTestPage(WebDriver driver) { super(driver); }

    public void open() { goTo("nav-mocktests"); }

    public void start(String category) {
        new Select(visible("mock-category")).selectByVisibleText(category);
        click("mock-start");
    }

    public boolean isTimerVisible() { return isDisplayed("mock-timer"); }

    /** Selects the first option (A) for every visible question. */
    public void answerAllWithOptionA() {
        driver.findElements(By.cssSelector("input[type='radio'][value='A']"))
                .forEach(el -> { if (!el.isSelected()) el.click(); });
    }

    public String submitAndGetResult() {
        click("mock-submit");
        return visible("mock-result").getText();
    }
}

