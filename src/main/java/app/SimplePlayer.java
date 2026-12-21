package app;

public class SimplePlayer extends Player {
    public SimplePlayer(Output output) {
        super(output);
    }

    public String play(MediaItem item) {
        return output.play(item.getTitle());
    }
}
