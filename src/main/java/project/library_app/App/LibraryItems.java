package project.library_app.App;

class Author {
    private String name;
    private int birthYear;

    public Author(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "name: " + name + ". birth year: " + birthYear;
    }

    @Override
    public boolean equals(Object o) {

        if (o == this) {
            return true;
        }

        if (!(o instanceof Author)) {
            return false;
        }

        Author a = (Author) o;
        return name == a.name && birthYear == a.birthYear;

    }
}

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
