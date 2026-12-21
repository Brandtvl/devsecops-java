# Структурные паттерны на Java

Единый учебный проект: музыкальный сервис. Все семь паттернов работают вместе в одном сценарии, показаны в `Main` и проверены в `StructuralTest`.

## Сценарий
1. Фасад `MusicFacade` создаёт библиотеку: плейлисты, треки и обложки.
2. Обложки по жанру выдаёт фабрика легковесов, поэтому на 4 трека создаётся 2 обложки (Flyweight).
3. Треки и плейлисты образуют дерево, длительность плейлиста считается по вложенным элементам (Composite).
4. Отдельные треки украшаются значком избранного или пометкой remastered (Decorator).
5. Плеер воспроизводит библиотеку на выбранном устройстве: колонки или наушники (Bridge).
6. Старое радио с чужим интерфейсом подключается как ещё одно устройство вывода (Adapter).
7. Загрузка треков идёт через прокси, который проверяет подписку и кэширует (Proxy).

## Паттерны и роли

| Паттерн | Классы | Роли |
|---|---|---|
| Adapter | `Output`, `LegacyRadio`, `RadioAdapter` | Target (`Output`), Adaptee (`LegacyRadio` с методом `broadcast`), Adapter (`RadioAdapter`) |
| Bridge | `Player`, `SimplePlayer`, `RepeatPlayer`, `Output`, `Speaker`, `Headphones` | Abstraction (`Player`), RefinedAbstraction (`SimplePlayer`, `RepeatPlayer`), Implementor (`Output`), ConcreteImplementor (`Speaker`, `Headphones`) |
| Composite | `MediaItem`, `Track`, `Playlist` | Component (`MediaItem`), Leaf (`Track`), Composite (`Playlist`) |
| Decorator | `MediaItem`, `ItemDecorator`, `FavoriteItem`, `RemasteredItem` | Component, Decorator (`ItemDecorator`), ConcreteDecorator |
| Facade | `MusicFacade` | Facade, скрывает фабрику обложек, прокси, плеер и сборку библиотеки |
| Flyweight | `Cover`, `CoverFactory` | Flyweight (`Cover`), FlyweightFactory (`CoverFactory`), клиент `Track` |
| Proxy | `StreamService`, `RealStreamService`, `StreamProxy` | Subject (`StreamService`), RealSubject (`RealStreamService`), Proxy (`StreamProxy`) |

## Запуск
```
mvn test
mvn package
java -jar target/structural-patterns.jar
```
