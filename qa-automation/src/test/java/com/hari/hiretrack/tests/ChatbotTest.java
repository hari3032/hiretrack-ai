package com.hari.hiretrack.tests;

import com.hari.hiretrack.pages.ChatbotPage;
import com.hari.hiretrack.pages.LoginPage;
import com.hari.hiretrack.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ChatbotTest extends BaseTest {

    @DataProvider(name = "questions")
    public Object[][] questions() {
        return new Object[][]{
                {"Prepare me for a Java interview", "java"},
                {"Selenium automation prep", "selenium"},
                {"Give me a 7-day preparation plan", "day"}
        };
    }

    @Test(dataProvider = "questions", groups = {"regression"})
    public void chatbotAnswers(String question, String expectedKeyword) {
        new LoginPage(driver).loginAsDemoCandidate();
        ChatbotPage chat = new ChatbotPage(driver);
        chat.open();
        String reply = chat.ask(question);
        Assert.assertTrue(reply.toLowerCase().contains(expectedKeyword),
                "Reply should mention " + expectedKeyword + ": " + reply);
    }
}

