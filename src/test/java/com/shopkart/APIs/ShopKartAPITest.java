package com.shopkart.APIs;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class ShopKartAPITest {

    @Test
    void userCanLogin() {
        String requestBody = """
            {
              "email": "alice@shopkart.test",
              "password": "alice@123"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
        .when()
                .post("http://localhost:8080/api/auth/login")
        .then()
                .statusCode(200)
                .body("token", notNullValue())
                .body("customerId", equalTo(1))
                .body("customer.id", equalTo(1))
                .body("customer.persona", equalTo("alice"))
                .body("customer.email", equalTo("alice@shopkart.test"))
                .body("customer.displayName", equalTo("Alice Rao"));
    }

    @Test
    void canSearchProducts() {
        given()
                .queryParam("q", "bottle")
        .when()
                .get("http://localhost:8080/api/products")
        .then()
                .statusCode(200)
                .body("size()", equalTo(1))
                .body("[0].sku", equalTo("SKU-BTL"))
                .body("[0].name", equalTo("Insulated Bottle"))
                .body("[0].category", equalTo("Fitness"))
                .body("[0].pricePaise", equalTo(34900))
                .body("[0].stock", equalTo(18))
                .body("[0].imageKey", equalTo("bottle"));
    }
}