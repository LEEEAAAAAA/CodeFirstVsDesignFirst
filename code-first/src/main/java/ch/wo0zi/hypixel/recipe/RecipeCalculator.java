package ch.wo0zi.hypixel.recipe;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class RecipeCalculator {
    private final RecipeBook recipeBook;

    public RecipeCalculator(RecipeBook recipeBook) {
        this.recipeBook = recipeBook;
    }

    public Map<String, Integer> calculateMaterials(String item, int amount) {
        Recipe recipe = recipeBook.find(item);

        if(recipe == null){
             return Map.of(item, amount);
        }

        Map<String, Integer> result = new HashMap<>();
        for(Ingredient ingredient : recipe.ingredients() ){
            Map<String, Integer> subResult =
                    calculateMaterials(ingredient.item(), amount * ingredient.amount());

            subResult.forEach((name, count) -> result.merge(name, count, Integer::sum));
        }
        return result;
    }
}
