package ch.wo0zi.hypixel.inventory;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@ApplicationScoped
public class Inventory {

    private static final Map<String, Integer> STARTING_ITEMS = Map.of(
            "ENCHANTED_REDSTONE", 474,
            "ENCHANTED_DIAMOND", 149,
            "ENCHANTED_IRON", 141,
            "ENCHANTED_GOLD", 109,
            "ENCHANTED_MITHRIL", 309,
            "ENCHANTED_COAL", 153
    );

    private final Path file;
    private final Map<String, Integer> items = new TreeMap<>();

    public Inventory(@ConfigProperty(name = "inventory.file") Path file) {
        this.file = file;
        if (Files.exists(file)) {
            load();
        } else {
            items.putAll(STARTING_ITEMS);
            save();
        }
    }

    public synchronized Map<String, Integer> all() {
        return new TreeMap<>(items);
    }

    public synchronized int amountOf(String item) {
        return items.getOrDefault(item, 0);
    }

    public synchronized void set(String item, int amount) {
        items.put(item, amount);
        save();
    }

    private void load() {
        try {
            for (String line : Files.readAllLines(file)) {
                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split("=");
                items.put(parts[0].trim(), Integer.parseInt(parts[1].trim()));
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + file, e);
        }
    }

    private void save() {
        List<String> lines = items.entrySet().stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue())
                .toList();
        try {
            if (file.getParent() != null) {
                Files.createDirectories(file.getParent());
            }
            Files.write(file, lines);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not write " + file, e);
        }
    }
}
