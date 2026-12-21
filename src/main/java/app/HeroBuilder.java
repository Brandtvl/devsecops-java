package app;

public class HeroBuilder {
    private String name = "Безымянный";
    private int health = 100;
    private Weapon weapon;
    private Armor armor;

    public HeroBuilder name(String name) {
        this.name = name;
        return this;
    }

    public HeroBuilder health(int health) {
        this.health = health;
        return this;
    }

    public HeroBuilder weapon(Weapon weapon) {
        this.weapon = weapon;
        return this;
    }

    public HeroBuilder armor(Armor armor) {
        this.armor = armor;
        return this;
    }

    public Hero build() {
        return new Hero(name, health, weapon, armor);
    }
}
