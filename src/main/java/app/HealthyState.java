package app;

public class HealthyState implements HeroState {
    public String getName() {
        return "Здоров";
    }

    public int modifyDamage(int damage) {
        return damage;
    }

    public boolean canAct() {
        return true;
    }

    public void update(Hero hero) {
        if (hero.getHealth() <= 0) {
            hero.setState(new DeadState());
        } else if (hero.getHealth() * 100 / hero.getMaxHealth() <= 40) {
            hero.setState(new WoundedState());
        }
    }
}
