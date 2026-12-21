package app;

public class RemasteredItem extends ItemDecorator {
    public RemasteredItem(MediaItem item) {
        super(item);
    }

    public String getTitle() {
        return item.getTitle() + " (remastered)";
    }
}
