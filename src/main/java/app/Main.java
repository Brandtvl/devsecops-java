package app;

public class Main {
    public static void main(String[] args) {
        MusicFacade facade = new MusicFacade(new SimplePlayer(new Speaker()), true);

        System.out.println("Composite + Decorator + Flyweight:");
        System.out.println(facade.showLibrary());
        System.out.println("Обложек создано: " + facade.coversCreated() + " на " + facade.tracksCount() + " трека");

        System.out.println();
        System.out.println("Bridge:");
        MusicFacade onHeadphones = new MusicFacade(new RepeatPlayer(new Headphones()), true);
        System.out.println(facade.playLibrary());
        System.out.println(onHeadphones.playLibrary());

        System.out.println();
        System.out.println("Adapter:");
        MusicFacade onRadio = new MusicFacade(new SimplePlayer(new RadioAdapter(new LegacyRadio())), true);
        System.out.println(onRadio.playLibrary());

        System.out.println();
        System.out.println("Proxy (подписка, кэш):");
        for (String line : facade.streamAll()) {
            System.out.println(line);
        }
        for (String line : facade.streamAll()) {
            System.out.println(line);
        }
        MusicFacade free = new MusicFacade(new SimplePlayer(new Speaker()), false);
        System.out.println(free.streamAll().get(0));
    }
}
