package app;

public interface BattleObserver {
    void onHealthChanged(Hero hero, int oldHealth);
}
