# Порождающие паттерны на Java

Единый учебный проект: генерация игрового уровня. Все паттерны работают вместе в `Main`.

## Сценарий
1. Читаем настройки игры (Singleton).
2. По теме из настроек выбираем набор снаряжения (Abstract Factory).
3. Собираем героя с этим снаряжением (Builder).
4. Копируем героя для напарника (Prototype).
5. Создаём врагов уровня (Factory Method).

## Паттерны и роли

| Паттерн | Классы | Роли |
|---|---|---|
| Singleton | `GameConfig` | приватный конструктор, `getInstance()` |
| Factory Method | `EnemyCreator`, `OrcCreator`, `SkeletonCreator`, `Enemy`, `Orc`, `Skeleton` | Creator, ConcreteCreator, Product, ConcreteProduct; метод `createEnemy()` |
| Abstract Factory | `EquipmentFactory`, `MedievalFactory`, `SciFiFactory`, `Weapon`, `Armor`, `Sword`, `Shield`, `Blaster`, `ForceField` | AbstractFactory, ConcreteFactory, AbstractProduct, ConcreteProduct |
| Builder | `HeroBuilder`, `Hero` | Builder (шаги `name`, `health`, `weapon`, `armor`), Product, метод `build()` |
| Prototype | `Hero` | Prototype с методом `copy()`, клиент `Main` |

## Запуск
```
mvn test
mvn package
java -jar target/patterns.jar
```
