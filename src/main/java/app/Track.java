package app;

public class Track implements MediaItem {
    private final String title;
    private final int seconds;
    private final Cover cover;

    public Track(String title, int seconds, Cover cover) {
        this.title = title;
        this.seconds = seconds;
        this.cover = cover;
    }

    public String getTitle() {
        return title;
    }

    public int getSeconds() {
        return seconds;
    }

    public Cover getCover() {
        return cover;
    }

    public String show(String indent) {
        return indent + "- " + title + " (" + seconds + " с, " + cover.getName() + ")";
    }
}
