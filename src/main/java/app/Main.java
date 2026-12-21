package app;

public class Main {
    public static void main(String[] args) {
        GameConfig config = GameConfig.getInstance();
        config.setTheme("scifi");
        config.setEnemyCount(3);
        System.out.println("1. Singleton: тема = " + config.getTheme() + ", врагов = " + config.getEnemyCount());
        System.out.println("   Тот же объект: " + (config == GameConfig.getInstance()));

        EquipmentFactory equipment = config.getTheme().equals("scifi") ? new SciFiFactory() : new MedievalFactory();
        System.out.println("2. Abstract Factory: " + equipment.createWeapon().getName() + " + " + equipment.createArmor().getName());

        Hero hero = new HeroBuilder()
                .name("Артур")
                .health(150)
                .weapon(equipment.createWeapon())
                .armor(equipment.createArmor())
                .build();
        System.out.println("3. Builder: " + hero);

        Hero partner = hero.copy();
        partner.setName("Мерлин");
        System.out.println("4. Prototype: " + partner);
        System.out.println("   Оригинал не изменился: " + hero);

        System.out.println("5. Factory Method:");
        EnemyCreator[] creators = {new OrcCreator(), new SkeletonCreator(), new OrcCreator()};
        for (int i = 0; i < config.getEnemyCount(); i++) {
            creators[i].spawn();
        }
    }
}
