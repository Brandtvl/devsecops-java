package app;

public class HealCommand implements Command {
    private final Hero hero;
    private final int amount;
    private int before;

    public HealCommand(Hero hero, int amount) {
        this.hero = hero;
        this.amount = amount;
    }

    public String getName() {
        return "Лечение +" + amount;
    }

    public void execute() {
        before = hero.getHealth();
        hero.heal(amount);
    }

    public void undo() {
        hero.setHealth(before);
    }
}
