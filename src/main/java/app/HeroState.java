package app;

public interface HeroState {
    String getName();

    int modifyDamage(int damage);

    boolean canAct();

    void update(Hero hero);
}
