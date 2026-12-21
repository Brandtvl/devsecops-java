package app;

public class AttackCommand implements Command {
    private final Hero hero;
    private final Enemy enemy;
    private int dealt;

    public AttackCommand(Hero hero, Enemy enemy) {
        this.hero = hero;
        this.enemy = enemy;
    }

    public String getName() {
        return "Атака (" + hero.getStrategy().getName() + ")";
    }

    public void execute() {
        dealt = hero.attackDamage();
        enemy.takeDamage(dealt);
        System.out.println("   " + hero.getName() + " бьёт: " + dealt + " урона, у " + enemy.getName() + " осталось " + enemy.getHealth());
    }

    public void undo() {
        enemy.heal(dealt);
        System.out.println("   Отмена атаки: у " + enemy.getName() + " снова " + enemy.getHealth());
    }
}
