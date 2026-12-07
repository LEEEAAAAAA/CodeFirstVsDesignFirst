package ch.wo0zi.hypixel.goal;

import io.quarkus.test.junit.QuarkusTest;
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
}
