package app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class StructuralTest {
    @Test
    void adapterUsesLegacyRadioAsOutput() {
        Output out = new RadioAdapter(new LegacyRadio());
        assertEquals("Радио в эфире: X", out.play("X"));
    }

    @Test
    void bridgeCombinesPlayerAndOutput() {
        Track t = new Track("T", 10, new Cover("c"));
        assertEquals("Колонки: T", new SimplePlayer(new Speaker()).play(t));
        assertEquals("Наушники: T | Наушники: T (повтор)", new RepeatPlayer(new Headphones()).play(t));
    }

    @Test
    void compositeSumsSeconds() {
        Playlist inner = new Playlist("in");
        inner.add(new Track("a", 10, new Cover("c")));
        Playlist outer = new Playlist("out");
        outer.add(inner);
        outer.add(new Track("b", 5, new Cover("c")));
        assertEquals(15, outer.getSeconds());
    }

    @Test
    void decoratorsWrapTitle() {
        MediaItem item = new FavoriteItem(new RemasteredItem(new Track("T", 1, new Cover("c"))));
        assertEquals("★ T (remastered)", item.getTitle());
        assertEquals(1, item.getSeconds());
    }

    @Test
    void flyweightSharesCovers() {
        CoverFactory f = new CoverFactory();
        assertSame(f.get("rock"), f.get("rock"));
        f.get("jazz");
        assertEquals(2, f.count());
    }

    @Test
    void proxyChecksAccessAndCaches() {
        Track t = new Track("T", 1, new Cover("c"));
        StreamService premium = new StreamProxy(new RealStreamService(), true);
        assertEquals("Загрузка с сервера: T", premium.stream(t));
        assertEquals("Из кэша: T", premium.stream(t));
        assertTrue(new StreamProxy(new RealStreamService(), false).stream(t).startsWith("Доступ закрыт"));
    }

    @Test
    void facadeHidesEverything() {
        MusicFacade f = new MusicFacade(new SimplePlayer(new Speaker()), true);
        assertEquals(4, f.streamAll().size());
        assertEquals(2, f.coversCreated());
        assertTrue(f.showLibrary().contains("[Моя библиотека]"));
    }
}
