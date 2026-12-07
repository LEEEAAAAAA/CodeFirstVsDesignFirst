package ch.wo0zi.hypixel.recipe;

import java.util.List;

public record Recipe(
        String name,
        List<Ingredient> ingredients
) {}
