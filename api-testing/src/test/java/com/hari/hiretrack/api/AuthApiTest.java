package com.hari.hiretrack.api;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthApiTest extends BaseApiTest {

    @Test
    public void healthCheck() {
        given().when().get("/api/health")
                .then().statusCode(200).body("status", equalTo("UP"));
    }

    @Test
    public void loginReturnsJwtAndRole() {
        given().contentType(ContentType.JSON)
                .body("{\"email\":\"candidate@hiretrack.demo\",\"password\":\"Demo@123\"}")
                .when().post("/api/auth/login")
                .then().statusCode(200)
                .body("token", notNullValue())
                .body("role", equalTo("CANDIDATE"));
    }

    @Test
    public void wrongPasswordReturns400() {
        given().contentType(ContentType.JSON)
                .body("{\"email\":\"candidate@hiretrack.demo\",\"password\":\"wrong\"}")
                .when().post("/api/auth/login")
                .then().statusCode(400);
    }

    @Test
    public void protectedEndpointWithoutTokenReturns401() {
        given().when().get("/api/jobs").then().statusCode(401);
    }

    @Test
    public void profileWithToken() {
        auth().when().get("/api/auth/profile")
                .then().statusCode(200)
                .body("email", equalTo("candidate@hiretrack.demo"));
    }
}

