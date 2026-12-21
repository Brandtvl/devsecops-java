package app;

public class FavoriteItem extends ItemDecorator {
    public FavoriteItem(MediaItem item) {
        super(item);
    }

    public String getTitle() {
        return "★ " + item.getTitle();
    }
}
