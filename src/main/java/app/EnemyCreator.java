package app;

public abstract class EnemyCreator {
    public abstract Enemy createEnemy();

    public Enemy spawn() {
        Enemy enemy = createEnemy();
        System.out.println("Появился враг: " + enemy.getName() + " (здоровье " + enemy.getHealth() + ")");
        return enemy;
    }
}
