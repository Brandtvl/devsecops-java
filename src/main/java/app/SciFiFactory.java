package app;

public class SciFiFactory implements EquipmentFactory {
    public Weapon createWeapon() { return new Blaster(); }
    public Armor createArmor() { return new ForceField(); }
}
