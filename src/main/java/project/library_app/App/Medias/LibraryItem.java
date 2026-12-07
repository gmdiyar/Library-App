package project.library_app.App.Medias;

public abstract class LibraryItem implements Comparable<LibraryItem>{
    private final String title;
    private final String isbn;
    private final int year;
    private int checkoutCount;

    public LibraryItem(String title, String isbn, int year) {
        this.title = title;
        this.isbn = isbn;
        this.year = year;
        this.checkoutCount = 0;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getYear() {
        return year;
    }

    public int getUnitsLent() {
        return checkoutCount;
    }

    public void recordCheckout() {
        checkoutCount++;
    }

    public abstract int getLoanPeriodDays();

    @Override
    public int compareTo(LibraryItem other) {
        return this.title.compareTo(other.title);
    }

    @Override
    public String toString() {
        return "Title: " + title
                + " Year: " + year
                + " ISBN: " + isbn
                + " Checked out: " + checkoutCount + " times. "
                + " Loan period: " + getLoanPeriodDays() + " days";
    }
}
