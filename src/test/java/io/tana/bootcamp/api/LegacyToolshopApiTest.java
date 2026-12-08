
package io.tana.bootcamp.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class LegacyToolshopApiTest {

    private static final String BASE_URL =
            "https://api.practicesoftwaretesting.com";

    @Test
    void productListReturnsOk() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/products")
        .then()
            .statusCode(200);
    }

    @Test
    void firstProductCanBeRetrievedById() {

        String firstProductId = given()
            .baseUri(BASE_URL)
        .when()
            .get("/products")
        .then()
            .statusCode(200)
            .body("data[0].id", notNullValue())
            .extract()
            .path("data[0].id");

        given()
            .baseUri(BASE_URL)
        .when()
            .get("/products/" + firstProductId)
        .then()
            .statusCode(200)
            .body("id", equalTo(firstProductId));
    }

    @Test
    void productCountIsGreaterThanZero() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/products")
        .then()
            .statusCode(200)
            .body("total", greaterThan(0));
    }

    @Test
    void brandsEndpointReturnsResponse() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/brands")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void categoriesEndpointReturnsSuccessfulResponse() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/categories")
        .then()
            .statusCode(200);
    }
}
