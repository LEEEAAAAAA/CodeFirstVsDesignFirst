package ch.wo0zi.hypixel.goal;

import ch.wo0zi.hypixel.inventory.Inventory;
import ch.wo0zi.hypixel.recipe.RecipeCalculator;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;

import java.util.Map;
import java.util.TreeMap;

@Path("/goals")
public class GoalResource {

    private final RecipeCalculator calculator;
    private final Inventory inventory;

    public GoalResource(RecipeCalculator calculator, Inventory inventory) {
        this.calculator = calculator;
        this.inventory = inventory;
    }

    /** GET /goals/MITHRIL_DRILL_SX_R226 → all raw materials needed */
    @GET
    @Path("/{item}")
    public Map<String, Integer> materials(@PathParam("item") String item,
                                          @QueryParam("amount") @DefaultValue("1") int amount) {
        return calculator.calculateMaterials(item, amount);
    }

    /** GET /goals/MITHRIL_DRILL_SX_R226/missing → needed minus what you own (only items still missing) */
    @GET
    @Path("/{item}/missing")
    public Map<String, Integer> missingMaterials(@PathParam("item") String item,
                                                 @QueryParam("amount") @DefaultValue("1") int amount) {
        Map<String, Integer> missing = new TreeMap<>();
        calculator.calculateMaterials(item, amount).forEach((name, needed) -> {
            int stillNeeded = needed - inventory.amountOf(name);
            if (stillNeeded > 0) {
                missing.put(name, stillNeeded);
            }
        });
        return missing;
    }
}
