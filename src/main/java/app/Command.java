package app;

public interface Command {
    String getName();

    void execute();

    void undo();
}
