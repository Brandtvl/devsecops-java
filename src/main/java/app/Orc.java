package app;

public class Orc extends Enemy {
    public Orc() {
        super("Орк", 60);
    }

    protected int calculateDamage() {
        return 20;
    }
}
