package app;

public class WoundedState implements HeroState {
    public String getName() {
        return "Ранен";
    }

    public int modifyDamage(int damage) {
        return damage / 2;
    }

    public boolean canAct() {
        return true;
    }

    public void update(Hero hero) {
        if (hero.getHealth() <= 0) {
            hero.setState(new DeadState());
        } else if (hero.getHealth() * 100 / hero.getMaxHealth() > 40) {
            hero.setState(new HealthyState());
        }
    }
}
