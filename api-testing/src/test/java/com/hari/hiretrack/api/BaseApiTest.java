package com.hari.hiretrack.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

/** Base class: logs in once and stores the JWT for protected endpoints. */
public class BaseApiTest {
    protected static String token;

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = System.getProperty("baseUrl", "http://localhost:8080");
        token = given().contentType(ContentType.JSON)
                .body("{\"email\":\"candidate@hiretrack.demo\",\"password\":\"Demo@123\"}")
                .when().post("/api/auth/login")
                .then().statusCode(200)
                .extract().path("token");
    }

    protected io.restassured.specification.RequestSpecification auth() {
        return given().header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON);
    }
}

