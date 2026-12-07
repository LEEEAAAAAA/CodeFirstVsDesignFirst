package ch.wo0zi.hypixel.minion;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import java.util.List;

@Path("/minions")
public class MinionResource {
    private final List<Minion> minions = List.of(
            new Minion("Diamond", 7, 16.9, 1),
            new Minion("Diamond", 5, 20, 1),
            new Minion("Cobblestone", 6, 7.7, 1),
            new Minion("Coal", 6, 9.6, 1),
            new Minion("Iron", 6, 11.2, 1),
            new Minion("Gold", 6, 14.4, 1),
            new Minion("Redstone", 5, 19.2, 4.5),
            new Minion("Redstone", 5, 22.7, 4.5),
            new Minion("Mithril", 5, 53.8, 1)
    );

    @GET
    public List<Minion> getAll(){
        return minions;
    }
}
