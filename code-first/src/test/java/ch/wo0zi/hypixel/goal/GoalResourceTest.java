package ch.wo0zi.hypixel.goal;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class GoalResourceTest {

    @Test
    void oneFuelCanisterNeeds320EnchantedCoal() {
        given()
                .when().get("/goals/FUEL_CANISTER")
                .then()
                .statusCode(200)
                .body("ENCHANTED_COAL", equalTo(320));
    }

    @Test
    void threeFuelCanistersNeed960EnchantedCoal() {
        given()
                .queryParam("amount", 3)
                .when().get("/goals/FUEL_CANISTER")
                .then()
                .statusCode(200)
                .body("ENCHANTED_COAL", equalTo(960));
    }

    @Test
    void missingSubtractsInventory() {
        // needs 320 ENCHANTED_COAL, we set the inventory to 153 → 167 missing
        given()
                .contentType(ContentType.JSON)
                .body("{\"amount\": 153}")
                .when().put("/inventory/ENCHANTED_COAL")
                .then()
                .statusCode(200);

        given()
                .when().get("/goals/FUEL_CANISTER/missing")
                .then()
                .statusCode(200)
                .body("ENCHANTED_COAL", equalTo(167));
    }
}
