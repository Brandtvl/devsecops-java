package app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BehavioralTest {
    private Hero newHero() {
        return new Hero("Тест", 100, 20, new SwordStrategy());
    }

    @Test
    void strategyChangesDamage() {
        Hero hero = newHero();
        assertEquals(20, hero.attackDamage());
        hero.setStrategy(new MagicStrategy());
        assertEquals(40, hero.attackDamage());
        hero.setStrategy(new BowStrategy());
        assertEquals(30, hero.attackDamage());
    }

    @Test
    void observerGetsNotified() {
        Hero hero = newHero();
        StatsObserver stats = new StatsObserver();
        hero.addObserver(stats);
        hero.takeDamage(30);
        hero.heal(10);
        assertEquals(30, stats.getTotalDamage());
        assertEquals(10, stats.getTotalHealed());
    }

    @Test
    void commandUndo() {
        Hero hero = newHero();
        Enemy orc = new Orc();
        CommandHistory history = new CommandHistory();
        history.run(new AttackCommand(hero, orc));
        assertEquals(40, orc.getHealth());
        history.undoLast();
        assertEquals(60, orc.getHealth());
        hero.takeDamage(50);
        history.run(new HealCommand(hero, 30));
        assertEquals(80, hero.getHealth());
        history.undoLast();
        assertEquals(50, hero.getHealth());
    }

    @Test
    void stateChangesWithHealth() {
        Hero hero = newHero();
        assertEquals("Здоров", hero.getState().getName());
        hero.takeDamage(70);
        assertEquals("Ранен", hero.getState().getName());
        assertEquals(10, hero.attackDamage());
        hero.heal(50);
        assertEquals("Здоров", hero.getState().getName());
        hero.takeDamage(100);
        assertEquals("Погиб", hero.getState().getName());
        assertEquals(0, hero.attackDamage());
        hero.heal(50);
        assertEquals(0, hero.getHealth());
        assertFalse(hero.getState().canAct());
    }

    @Test
    void templateMethodDifferentEnemies() {
        Hero hero = newHero();
        new Orc().takeTurn(hero);
        assertEquals(80, hero.getHealth());
        new Dragon().takeTurn(hero);
        assertEquals(50, hero.getHealth());
        assertTrue(new Orc().getHealth() > 0);
    }
}
