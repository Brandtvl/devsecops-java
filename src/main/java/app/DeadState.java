package app;

public class DeadState implements HeroState {
    public String getName() {
        return "Погиб";
    }

    public int modifyDamage(int damage) {
        return 0;
    }

    public boolean canAct() {
        return false;
    }

    public void update(Hero hero) {
    }
}
