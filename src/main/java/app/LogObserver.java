package app;

public class LogObserver implements BattleObserver {
    public void onHealthChanged(Hero hero, int oldHealth) {
        System.out.println("   [Лог] " + hero.getName() + ": " + oldHealth + " -> " + hero.getHealth()
                + " HP, состояние: " + hero.getState().getName());
    }
}
