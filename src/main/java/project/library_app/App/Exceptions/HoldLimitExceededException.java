package project.library_app.App.Exceptions;

public class HoldLimitExceededException extends LibraryException {
    public HoldLimitExceededException(String message) {
        super(message);
    }
}
