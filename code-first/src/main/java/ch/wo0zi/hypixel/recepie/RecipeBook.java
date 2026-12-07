package ch.wo0zi.hypixel.recepie;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@ApplicationScoped
public class RecipeBook {
    private final Map<String, Recipe> recipes = Stream.of(
            new Recipe("MITHRIL_DRILL_SX_R326", List.of(
                    new Ingredient("MITHRIL_DRILL_SX_R226", 1),
                    new Ingredient("GOLDEN_PLATE", 1),
                    new Ingredient("MITHRIL_PLATE", 1))),
            new Recipe("MITHRIL_DRILL_SX_R226", List.of(
                    new Ingredient("REFINED_MITHRIL", 3),
                    new Ingredient("FUEL_CANISTER", 1),
                    new Ingredient("DRILL_MOTOR", 1))),
            new Recipe("DRILL_MOTOR", List.of(
                    new Ingredient("TREASURITE", 10),
                    new Ingredient("ENCHANTED_IRON_BLOCK", 1),
                    new Ingredient("ENCHANTED_REDSTONE_BLOCK", 3),
                    new Ingredient("GOLDEN_PLATE", 1))),
            new Recipe("GOLDEN_PLATE", List.of(
                    new Ingredient("REFINED_DIAMOND", 1),
                    new Ingredient("ENCHANTED_GOLD_BLOCK", 2),
                    new Ingredient("GLACITE_JEWEL", 5))),
            new Recipe("MITHRIL_PLATE", List.of(
                    new Ingredient("REFINED_TITANIUM", 1),
                    new Ingredient("REFINED_MITHRIL", 5),
                    new Ingredient("GOLDEN_PLATE", 1),
                    new Ingredient("ENCHANTED_IRON_BLOCK", 1))),
            new Recipe("FUEL_CANISTER", List.of(new Ingredient("ENCHANTED_COAL_BLOCK", 2))),
            new Recipe("REFINED_MITHRIL", List.of(new Ingredient("ENCHANTED_MITHRIL", 160))),
            new Recipe("REFINED_DIAMOND", List.of(new Ingredient("ENCHANTED_DIAMOND_BLOCK", 2))),
            new Recipe("REFINED_TITANIUM", List.of(new Ingredient("ENCHANTED_TITANIUM", 16))),
            new Recipe("ENCHANTED_DIAMOND_BLOCK", List.of(new Ingredient("ENCHANTED_DIAMOND", 160))),
            new Recipe("ENCHANTED_GOLD_BLOCK", List.of(new Ingredient("ENCHANTED_GOLD", 160))),
            new Recipe("ENCHANTED_IRON_BLOCK", List.of(new Ingredient("ENCHANTED_IRON", 160))),
            new Recipe("ENCHANTED_REDSTONE_BLOCK", List.of(new Ingredient("ENCHANTED_REDSTONE", 160))),
            new Recipe("ENCHANTED_COAL_BLOCK", List.of(new Ingredient("ENCHANTED_COAL", 160)))
    ).collect(Collectors.toMap(Recipe::name, Function.identity()));

    public Recipe find(String item){
        return recipes.get(item);
    }
}
