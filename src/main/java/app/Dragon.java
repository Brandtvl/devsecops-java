package app;

public class Dragon extends Enemy {
    public Dragon() {
        super("Дракон", 100);
    }

    protected void prepare() {
        System.out.println("   Дракон делает глубокий вдох");
    }

    protected int calculateDamage() {
        return 30;
    }

    protected void finish() {
        System.out.println("   Дракон выпускает дым");
    }
}
