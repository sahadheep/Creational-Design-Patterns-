import java.util.HashMap;
import java.util.Map;

public class SheepRegistry {

    private Map<String, Sheep> registry = new HashMap<>();

    // Add prototype
    public void addSheep(String key, Sheep sheep) {
        registry.put(key, sheep);
    }

    // Get clone of prototype
    public Sheep getSheep(String key) {
        Sheep sheep = registry.get(key);
        if (sheep == null) {
            return null;
        }
        return sheep.clone();
    }
}