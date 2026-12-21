package app;

public abstract class Enemy {
    private final String name;
    private final int maxHealth;
    private int health;

    protected Enemy(String name, int health) {
        this.name = name;
        this.maxHealth = health;
        this.health = health;
    }

    public final void takeTurn(Hero hero) {
        System.out.println(" " + name + " ходит:");
        prepare();
        int damage = calculateDamage();
        System.out.println("   " + name + " атакует " + hero.getName() + " на " + damage);
        hero.takeDamage(damage);
        finish();
    }

    protected void prepare() {
    }

    protected abstract int calculateDamage();

    protected void finish() {
    }

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    public void heal(int amount) {
        health = Math.min(maxHealth, health + amount);
    }

    public boolean isDead() {
        return health == 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }
}
