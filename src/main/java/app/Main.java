package app;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero("Артур", 100, 20, new SwordStrategy());
        LogObserver log = new LogObserver();
        StatsObserver stats = new StatsObserver();
        hero.addObserver(log);
        hero.addObserver(stats);
        Enemy dragon = new Dragon();
        CommandHistory history = new CommandHistory();
        System.out.println("Бой: " + hero.getName() + " против " + dragon.getName() + " (" + dragon.getHealth() + " HP)");

        System.out.println("\n1. Strategy + Command: атака мечом, потом магией");
        history.run(new AttackCommand(hero, dragon));
        hero.setStrategy(new MagicStrategy());
        history.run(new AttackCommand(hero, dragon));

        System.out.println("\n2. Template Method + Observer: два хода дракона");
        dragon.takeTurn(hero);
        dragon.takeTurn(hero);

        System.out.println("\n3. State: герой ранен, урон уменьшился вдвое");
        System.out.println("   Состояние: " + hero.getState().getName() + ", урон магией: " + hero.attackDamage());
        history.run(new AttackCommand(hero, dragon));

        System.out.println("\n4. Command: лечение и отмена действий");
        history.run(new HealCommand(hero, 50));
        System.out.println("   Состояние: " + hero.getState().getName() + ", урон магией: " + hero.attackDamage());
        history.undoLast();
        history.undoLast();

        System.out.println("\n5. Template Method с другим врагом, State: смерть героя");
        Enemy orc = new Orc();
        orc.takeTurn(hero);
        orc.takeTurn(hero);
        System.out.println("   Состояние: " + hero.getState().getName() + ", урон: " + hero.attackDamage());
        history.run(new HealCommand(hero, 50));

        System.out.println("\nСтатистика (Observer): получено урона " + stats.getTotalDamage() + ", вылечено " + stats.getTotalHealed());
    }
}
