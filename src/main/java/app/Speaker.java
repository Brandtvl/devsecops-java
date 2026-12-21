package app;

public class Speaker implements Output {
    public String play(String title) {
        return "Колонки: " + title;
    }
}
