package app;

import java.util.ArrayList;
import java.util.List;

public class MusicFacade {
    private final CoverFactory covers = new CoverFactory();
    private final List<Track> tracks = new ArrayList<>();
    private final StreamService stream;
    private final Player player;
    private final Playlist library = new Playlist("Моя библиотека");

    public MusicFacade(Player player, boolean premium) {
        this.player = player;
        this.stream = new StreamProxy(new RealStreamService(), premium);
        fillLibrary();
    }

    private void fillLibrary() {
        Track a = new Track("Bohemian Rhapsody", 354, covers.get("rock"));
        Track b = new Track("Hotel California", 391, covers.get("rock"));
        Track c = new Track("Take Five", 324, covers.get("jazz"));
        Track d = new Track("Smooth Operator", 258, covers.get("jazz"));
        tracks.add(a);
        tracks.add(b);
        tracks.add(c);
        tracks.add(d);

        Playlist rock = new Playlist("Рок");
        rock.add(new FavoriteItem(a));
        rock.add(b);
        Playlist jazz = new Playlist("Джаз");
        jazz.add(new RemasteredItem(c));
        jazz.add(d);

        library.add(rock);
        library.add(jazz);
    }

    public String showLibrary() {
        return library.show("");
    }

    public String playLibrary() {
        return player.play(library);
    }

    public List<String> streamAll() {
        List<String> lines = new ArrayList<>();
        for (Track track : tracks) {
            lines.add(stream.stream(track));
        }
        return lines;
    }

    public int coversCreated() {
        return covers.count();
    }

    public int tracksCount() {
        return tracks.size();
    }
}
