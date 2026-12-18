package com.hari.hiretrack.api;

import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

public class JobAndApplicationApiTest extends BaseApiTest {

    @Test
    public void listJobsWithPagination() {
        auth().queryParam("page", 0).queryParam("size", 5)
                .when().get("/api/jobs")
                .then().statusCode(200)
                .body("content.size()", lessThanOrEqualTo(5))
                .body("totalElements", greaterThan(0));
    }

    @Test
    public void searchJobsByKeywordAndLocation() {
        auth().queryParam("q", "Selenium").queryParam("location", "Hyderabad")
                .when().get("/api/jobs")
                .then().statusCode(200)
                .body("content.location", everyItem(equalTo("Hyderabad")));
    }

    @Test
    public void createJobAndTrackApplication() {
        Integer jobId = auth()
                .body("{\"company\":\"ApiTest Labs\",\"title\":\"Java Developer\","
                        + "\"location\":\"Bangalore\",\"experience\":\"0-1 years\","
                        + "\"salaryMinLpa\":3.0,\"salaryMaxLpa\":5.0,"
                        + "\"skillsRequired\":\"Core Java, Spring Boot, MySQL\","
                        + "\"description\":\"API test job\"}")
                .when().post("/api/jobs")
                .then().statusCode(201)
                .body("company", equalTo("ApiTest Labs"))
                .extract().path("id");

        Integer appId = auth()
                .body("{\"jobId\":" + jobId + ",\"stage\":\"APPLIED\",\"matchScore\":80}")
                .when().post("/api/applications")
                .then().statusCode(201)
                .body("stage", equalTo("APPLIED"))
                .extract().path("id");

        auth().body("{\"stage\":\"SCREENING\"}")
                .when().patch("/api/applications/" + appId + "/stage")
                .then().statusCode(200)
                .body("stage", equalTo("SCREENING"));
    }

    @Test
    public void pipelineReturnsApplications() {
        auth().when().get("/api/applications/pipeline")
                .then().statusCode(200)
                .body("size()", greaterThan(0));
    }
}

