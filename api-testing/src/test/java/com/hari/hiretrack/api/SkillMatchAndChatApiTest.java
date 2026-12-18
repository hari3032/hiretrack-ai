package com.hari.hiretrack.api;

import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

public class SkillMatchAndChatApiTest extends BaseApiTest {

    @Test
    public void skillMatchComputesPercent() {
        auth().body("{\"candidateSkills\":\"Core Java, Spring Boot, ReactJS, Selenium\","
                        + "\"jobSkills\":\"Java, Spring Boot, Hibernate, React.js\"}")
                .when().post("/api/skill-match")
                .then().statusCode(200)
                .body("matchPercent", equalTo(75))
                .body("missingSkills", hasItem("hibernate"));
    }

    @Test
    public void chatbotFallbackAnswers() {
        auth().body("{\"message\":\"Prepare me for a Java interview\",\"context\":\"\"}")
                .when().post("/api/ai/chat")
                .then().statusCode(200)
                .body("reply", containsStringIgnoringCase("java"))
                .body("mode", anyOf(equalTo("spring-ai"), equalTo("built-in-assistant")));
    }

    @Test
    public void dashboardAndReports() {
        auth().when().get("/api/dashboard")
                .then().statusCode(200)
                .body("totalApplications", greaterThanOrEqualTo(0))
                .body("byStage", notNullValue());
        auth().when().get("/api/reports")
                .then().statusCode(200)
                .body("funnel", notNullValue())
                .body("byLocation", notNullValue());
    }

    @Test
    public void mockTestQuestionsHideAnswers() {
        auth().queryParam("category", "Core Java").queryParam("limit", 5)
                .when().get("/api/mock-tests/questions")
                .then().statusCode(200)
                .body("size()", greaterThan(0))
                .body("[0].correctOption", nullValue());
    }
}

