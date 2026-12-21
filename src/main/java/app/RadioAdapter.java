package app;

public class RadioAdapter implements Output {
    private final LegacyRadio radio;

    public RadioAdapter(LegacyRadio radio) {
        this.radio = radio;
    }

    public String play(String title) {
        return radio.broadcast(title);
    }
}
