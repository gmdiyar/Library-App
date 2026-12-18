package project.library_app.App.Medias;

import project.library_app.Required.HoldQueue;

public abstract class LibraryItem implements Comparable<LibraryItem>{
    private final String title;
    private final String isbn;
    private final int year;
    private int checkoutCount;
    private final HoldQueue holds = new HoldQueue();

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

    public HoldQueue getHolds() {
        return holds;
    }

    // Each item type sets its own loan period
    public abstract int getLoanPeriodDays();

    // Natural order is alphabetical by title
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
