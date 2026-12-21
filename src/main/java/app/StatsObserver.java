package app;

public class StatsObserver implements BattleObserver {
    private int totalDamage;
    private int totalHealed;

    public void onHealthChanged(Hero hero, int oldHealth) {
        int diff = hero.getHealth() - oldHealth;
        if (diff < 0) {
            totalDamage += -diff;
        } else {
            totalHealed += diff;
        }
    }

    public int getTotalDamage() {
        return totalDamage;
    }

    public int getTotalHealed() {
        return totalHealed;
    }
}
