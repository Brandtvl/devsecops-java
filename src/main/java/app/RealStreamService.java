package app;

public class RealStreamService implements StreamService {
    public String stream(Track track) {
        return "Загрузка с сервера: " + track.getTitle();
    }
}
