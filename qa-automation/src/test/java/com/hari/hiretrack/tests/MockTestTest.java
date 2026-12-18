package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.pages.MockTestPage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MockTestTest extends BaseTest {
    @Test(groups = {"regression"})
    public void attemptMockTestShowsScore() {
        new LoginPage(driver).loginAsDemoCandidate();
        MockTestPage mock = new MockTestPage(driver);
        mock.open();
        mock.start("Core Java");
        Assert.assertTrue(mock.isTimerVisible(), "Timer should be visible during the test");
        mock.answerAllWithOptionA();
        String result = mock.submitAndGetResult();
        Assert.assertTrue(result.contains("%"), result);
    }
}

