package ch.wo0zi.hypixel.inventory;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class InventoryResourceTest {

    @Test
    void putThenGetReturnsNewAmount() {
        given()
                .contentType(ContentType.JSON)
                .body("{\"amount\": 42}")
                .when().put("/inventory/TREASURITE")
                .then()
                .statusCode(200)
                .body("TREASURITE", equalTo(42));

        given()
                .when().get("/inventory")
                .then()
                .statusCode(200)
                .body("TREASURITE", equalTo(42));
    }

    @Test
    void negativeAmountIsRejected() {
        given()
                .contentType(ContentType.JSON)
                .body("{\"amount\": -1}")
                .when().put("/inventory/TREASURITE")
                .then()
                .statusCode(400);
    }
}
