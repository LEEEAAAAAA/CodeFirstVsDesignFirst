package ch.wo0zi.hypixel.goal;

import ch.wo0zi.hypixel.recipe.RecipeCalculator;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;

import java.util.Map;

@Path("/goals")
public class GoalResource {

    private final RecipeCalculator calculator;

    public GoalResource(RecipeCalculator calculator) {
        this.calculator = calculator;
    }

    @GET
    @Path("/{item}")
    public Map<String, Integer> materials(@PathParam("item") String item,
                                          @QueryParam("amount") @DefaultValue("1") int amount) {
        return calculator.calculateMaterials(item, amount);
    }
}
