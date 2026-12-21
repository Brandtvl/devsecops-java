# Поведенческие паттерны на Java

Единый учебный проект: бой героя с врагами. Все пять паттернов работают вместе в одном сценарии и показаны в `Main`, а также проверены тестами в `BehavioralTest`.

## Сценарий
1. Герой Артур выбирает способ атаки (Strategy).
2. Каждое действие героя оформлено как команда, которую можно отменить (Command).
3. Враги ходят по одному и тому же шаблону хода (Template Method).
4. При любом изменении здоровья героя об этом узнают логгер и статистика (Observer).
5. От здоровья зависит состояние героя: здоров, ранен, погиб, и от него зависит урон (State).

## Паттерны и роли

| Паттерн | Классы | Роли |
|---|---|---|
| Strategy | `AttackStrategy`, `SwordStrategy`, `MagicStrategy`, `BowStrategy`, `Hero` | Strategy (интерфейс), ConcreteStrategy, Context (`Hero`, метод `setStrategy`) |
| Observer | `BattleObserver`, `LogObserver`, `StatsObserver`, `Hero` | Observer, ConcreteObserver, Subject (`Hero`, метод `addObserver`, оповещение в `setHealth`) |
| Command | `Command`, `AttackCommand`, `HealCommand`, `CommandHistory`, `Hero`, `Enemy` | Command, ConcreteCommand (`execute`, `undo`), Receiver (`Hero`, `Enemy`), Invoker (`CommandHistory`), Client (`Main`) |
| State | `HeroState`, `HealthyState`, `WoundedState`, `DeadState`, `Hero` | State, ConcreteState, Context (`Hero`); состояния сами переключают друг друга в `update` |
| Template Method | `Enemy`, `Orc`, `Dragon` | AbstractClass (`Enemy.takeTurn` задаёт шаги), ConcreteClass (`calculateDamage`, необязательные `prepare` и `finish`) |

## Запуск
```
mvn test
mvn package
java -jar target/behavioral-patterns.jar
```
