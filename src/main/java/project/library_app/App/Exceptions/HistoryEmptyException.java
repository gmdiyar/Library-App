package project.library_app.App.Exceptions;

public class HistoryEmptyException extends RuntimeException {
    public HistoryEmptyException(int capacity) {
        super("History is empty (capacity " + capacity + ")");
    }
}
