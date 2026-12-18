package com.hari.hiretrack.pages;

import org.openqa.selenium.WebDriver;

public class SkillMatchPage extends BasePage {
    public SkillMatchPage(WebDriver driver) { super(driver); }

    public void open() { goTo("nav-skillmatch"); }

    public String computeMatch(String candidateSkills, String jobSkills) {
        type("candidate-skills", candidateSkills);
        type("job-skills-input", jobSkills);
        click("skill-match-button");
        return visible("match-result").getText();
    }
}

