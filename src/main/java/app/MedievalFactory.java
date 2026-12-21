package app;

public class MedievalFactory implements EquipmentFactory {
    public Weapon createWeapon() { return new Sword(); }
    public Armor createArmor() { return new Shield(); }
}
