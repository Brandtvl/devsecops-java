package app;

import java.util.ArrayList;
import java.util.List;

public class Playlist implements MediaItem {
    private final String name;
    private final List<MediaItem> items = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void add(MediaItem item) {
        items.add(item);
    }

    public String getTitle() {
        return name;
    }

    public int getSeconds() {
        int sum = 0;
        for (MediaItem item : items) {
            sum += item.getSeconds();
        }
        return sum;
    }

    public String show(String indent) {
        StringBuilder sb = new StringBuilder(indent + "[" + name + "] " + getSeconds() + " с");
        for (MediaItem item : items) {
            sb.append("\n").append(item.show(indent + "  "));
        }
        return sb.toString();
    }
}
