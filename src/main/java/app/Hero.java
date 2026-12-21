package app;

import java.util.ArrayList;
import java.util.List;

public class Hero {
    private final String name;
    private final int maxHealth;
    private final int basePower;
    private int health;
    private AttackStrategy strategy;
    private HeroState state = new HealthyState();
    private final List<BattleObserver> observers = new ArrayList<>();

    public Hero(String name, int maxHealth, int basePower, AttackStrategy strategy) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.basePower = basePower;
        this.strategy = strategy;
    }

    public void addObserver(BattleObserver observer) {
        observers.add(observer);
    }

    public void setStrategy(AttackStrategy strategy) {
        this.strategy = strategy;
    }

    public AttackStrategy getStrategy() {
        return strategy;
    }

    public void setState(HeroState state) {
        this.state = state;
    }

    public HeroState getState() {
        return state;
    }

    public int attackDamage() {
        return state.modifyDamage(strategy.calculate(basePower));
    }

    public void setHealth(int newHealth) {
        int oldHealth = health;
        health = Math.max(0, Math.min(maxHealth, newHealth));
        state.update(this);
        for (BattleObserver observer : observers) {
            observer.onHealthChanged(this, oldHealth);
        }
    }

    public void takeDamage(int damage) {
        setHealth(health - damage);
    }

    public void heal(int amount) {
        if (state.canAct()) {
            setHealth(health + amount);
        }
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }
}
