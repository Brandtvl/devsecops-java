package app;

public abstract class Player {
    protected final Output output;

    public Player(Output output) {
        this.output = output;
    }

    public abstract String play(MediaItem item);
}
