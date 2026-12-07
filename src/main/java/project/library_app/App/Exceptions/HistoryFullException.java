package project.library_app.App.Exceptions;

public class HistoryFullException extends RuntimeException {
    public HistoryFullException(int capacity) {
        super("History is full (capacity " + capacity + ")");
    }
}
