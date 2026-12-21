package app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PatternsTest {
    @Test
    void singletonReturnsSameObject() {
        assertSame(GameConfig.getInstance(), GameConfig.getInstance());
    }

    @Test
    void factoryMethodCreatesRightEnemy() {
        assertTrue(new OrcCreator().createEnemy() instanceof Orc);
        assertTrue(new SkeletonCreator().createEnemy() instanceof Skeleton);
    }

    @Test
    void abstractFactoryCreatesMatchingFamily() {
        EquipmentFactory f = new SciFiFactory();
        assertTrue(f.createWeapon() instanceof Blaster);
        assertTrue(f.createArmor() instanceof ForceField);
    }

    @Test
    void builderBuildsHero() {
        Hero h = new HeroBuilder().name("Тест").health(10).weapon(new Sword()).armor(new Shield()).build();
        assertEquals("Тест", h.getName());
        assertEquals(10, h.getHealth());
    }

    @Test
    void prototypeCopiesHero() {
        Hero h = new HeroBuilder().name("А").weapon(new Sword()).armor(new Shield()).build();
        Hero c = h.copy();
        c.setName("Б");
        assertNotSame(h, c);
        assertEquals("А", h.getName());
        assertEquals(h.getWeapon(), c.getWeapon());
    }
}
