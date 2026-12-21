package app;

public class Hero {
    private String name;
    private int health;
    private Weapon weapon;
    private Armor armor;

    public Hero(String name, int health, Weapon weapon, Armor armor) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
        this.armor = armor;
    }

    public Hero copy() {
        return new Hero(name, health, weapon, armor);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getHealth() { return health; }
    public Weapon getWeapon() { return weapon; }
    public Armor getArmor() { return armor; }

    public String toString() {
        return name + " [здоровье " + health + ", оружие: " + weapon.getName() + ", броня: " + armor.getName() + "]";
    }
}
