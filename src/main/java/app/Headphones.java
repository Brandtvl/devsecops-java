package app;

public class Headphones implements Output {
    public String play(String title) {
        return "Наушники: " + title;
    }
}
