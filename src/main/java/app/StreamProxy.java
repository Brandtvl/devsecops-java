package app;

import java.util.HashSet;
import java.util.Set;

public class StreamProxy implements StreamService {
    private final StreamService real;
    private final boolean premium;
    private final Set<String> cache = new HashSet<>();

    public StreamProxy(StreamService real, boolean premium) {
        this.real = real;
        this.premium = premium;
    }

    public String stream(Track track) {
        if (!premium) {
            return "Доступ закрыт, нужна подписка: " + track.getTitle();
        }
        if (cache.contains(track.getTitle())) {
            return "Из кэша: " + track.getTitle();
        }
        cache.add(track.getTitle());
        return real.stream(track);
    }
}
