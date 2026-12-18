package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.pages.SkillMatchPage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SkillMatchTest extends BaseTest {
    @Test(groups = {"regression"})
    public void skillMatchShowsPercentAndMissingSkills() {
        new LoginPage(driver).loginAsDemoCandidate();
        SkillMatchPage page = new SkillMatchPage(driver);
        page.open();
        String result = page.computeMatch(
                "Core Java, Spring Boot, ReactJS, Selenium, MySQL",
                "Java, Spring Boot, Hibernate, React.js, Selenium, REST Assured");
        Assert.assertTrue(result.contains("%"), result);
        Assert.assertTrue(result.toLowerCase().contains("hibernate"), result);
        Assert.assertTrue(result.toLowerCase().contains("rest assured"), result);
    }
}

