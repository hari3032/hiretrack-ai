package com.hari.hiretrack.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PipelinePage extends BasePage {
    public PipelinePage(WebDriver driver) { super(driver); }

    public void open() { goTo("nav-pipeline"); }
    public boolean isLoaded() { return isDisplayed("pipeline-board"); }

    public int cardsInStage(String stage) {
        WebElement column = visible("stage-" + stage);
        return column.findElements(By.cssSelector("[data-testid='pipeline-card']")).size();
    }

    /** Clicks the first available "Move to next stage" button. Returns true if moved. */
    public boolean moveFirstCardForward() {
        var buttons = driver.findElements(By.cssSelector("[data-testid^='move-next-']"));
        if (buttons.isEmpty()) return false;
        buttons.get(0).click();
        return true;
    }
}

