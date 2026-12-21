package app;

public class GameConfig {
    private static GameConfig instance;
    private String theme = "medieval";
    private int enemyCount = 2;

    private GameConfig() {
    }

    public static GameConfig getInstance() {
        if (instance == null) {
            instance = new GameConfig();
        }
        return instance;
    }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
    public int getEnemyCount() { return enemyCount; }
    public void setEnemyCount(int enemyCount) { this.enemyCount = enemyCount; }
}
