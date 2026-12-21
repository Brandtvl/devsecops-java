package app;

import java.util.HashMap;
import java.util.Map;

public class CoverFactory {
    private final Map<String, Cover> covers = new HashMap<>();

    public Cover get(String genre) {
        return covers.computeIfAbsent(genre, g -> new Cover("cover-" + g + ".png"));
    }

    public int count() {
        return covers.size();
    }
}
