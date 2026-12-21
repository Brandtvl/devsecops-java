package app;

public abstract class ItemDecorator implements MediaItem {
    protected final MediaItem item;

    public ItemDecorator(MediaItem item) {
        this.item = item;
    }

    public String getTitle() {
        return item.getTitle();
    }

    public int getSeconds() {
        return item.getSeconds();
    }

    public String show(String indent) {
        return indent + "- " + getTitle() + " (" + getSeconds() + " с)";
    }
}
