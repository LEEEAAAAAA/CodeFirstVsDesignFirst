package ch.wo0zi.hypixel.inventory;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

import java.util.Map;

@Path("/inventory")
public class InventoryResource {

    private final Inventory inventory;

    public InventoryResource(Inventory inventory) {
        this.inventory = inventory;
    }

    @GET
    public Map<String, Integer> all() {
        return inventory.all();
    }

    @PUT
    @Path("/{item}")
    public Map<String, Integer> set(@PathParam("item") String item, AmountRequest request) {
        if (request == null || request.amount() < 0) {
            throw new BadRequestException("amount must be 0 or more");
        }
        inventory.set(item, request.amount());
        return Map.of(item, inventory.amountOf(item));
    }
}
