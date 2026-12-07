package ch.wo0zi.hypixel.recepie;

import java.util.List;

public record Recipe(
        String name,
        List<Ingredient> ingredients
) {}
