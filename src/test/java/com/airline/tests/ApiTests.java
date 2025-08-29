package com.airline.tests;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.containsString;

public class ApiTests {

    @Test
    public void reservePostReturns200() {
        RestAssured.baseURI = "https://blazedemo.com";
        given()
            .formParam("fromPort", "Paris")
            .formParam("toPort", "London")
        .when()
            .post("/reserve.php")
        .then()
            .statusCode(200)
            .body(containsString("Flights from"));
    }
}
