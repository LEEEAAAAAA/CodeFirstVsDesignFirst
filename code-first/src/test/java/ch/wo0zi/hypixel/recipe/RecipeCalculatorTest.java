package ch.wo0zi.hypixel.recipe;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


class RecipeCalculatorTest {

    RecipeCalculator calculator = new RecipeCalculator(new RecipeBook());

    @Test
    void oneFuelCanisterNeeds320EnchantedCoal() {
        Map<String, Integer> result = calculator.calculateMaterials("FUEL_CANISTER", 1);

        assertEquals(320, result.get("ENCHANTED_COAL"));
    }
}