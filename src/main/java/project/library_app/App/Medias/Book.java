package project.library_app.App.Medias;

import java.util.Objects;

public class Book extends AbstractLibraryItem {

    private final Author author;

    public Book(String title, Author author, int id, int year) {
        super(title, id, year);
        this.author = author;
    }

    public String getTitle() {
        return super.getTitle();
    }

    public String getAuthor() {
        return author.getName();
    }

    public int getId() {
        return super.getId();
    }

    public int getYear() {
        return super.getYear();
    }

    public int getUnitsLent() {
        return 0;
    }

    @Override
    public int getLoanPeriodDays() {
        return 21;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(author);
    }

}
