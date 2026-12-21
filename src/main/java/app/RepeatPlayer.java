package app;

public class RepeatPlayer extends Player {
    public RepeatPlayer(Output output) {
        super(output);
    }

    public String play(MediaItem item) {
        String line = output.play(item.getTitle());
        return line + " | " + line + " (повтор)";
    }
}
