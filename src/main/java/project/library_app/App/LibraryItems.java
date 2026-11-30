package project.library_app.App;

class Book extends AbstractLibraryItem {

    private final Author author;

    public Book(String title, Author author, String ISBN, int year) {
        super(title, ISBN, year);
        this.author = author;
    }

    @Override
    public int getLoanPeriodDays() {
        return 21;
    }
}

public class LibraryItems {
}
