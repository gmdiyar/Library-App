package project.library_app.App.Medias;

import java.util.Objects;

public class Book extends LibraryItem implements Renewable {

    private final Author author;

    public Book(String title, Author author, String isbn, int year) {
        super(title, isbn, year);
        this.author = author;
    }

    public String getTitle() {
        return super.getTitle();
    }

    public String getAuthor() {
        return author.getName();
    }

    public int getYear() {
        return super.getYear();
    }

    @Override
    public int getLoanPeriodDays() {
        return 21;
    }

    @Override
    public boolean renew() {
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Book)) {
            return false;
        }
        Book other = (Book) obj;
        return Objects.equals(getIsbn(), other.getIsbn());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getIsbn());
    }

}
