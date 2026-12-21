package app;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {
    private final Deque<Command> history = new ArrayDeque<>();

    public void run(Command command) {
        System.out.println(" > " + command.getName());
        command.execute();
        history.push(command);
    }

    public void undoLast() {
        if (history.isEmpty()) {
            return;
        }
        Command command = history.pop();
        System.out.println(" < Отмена: " + command.getName());
        command.undo();
    }

    public int size() {
        return history.size();
    }
}
