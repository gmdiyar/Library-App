package project.library_app.App;

public abstract class AbstractLibraryItem implements Comparable<AbstractLibraryItem>{
    private final String title;
    private final String ISBN;
    private final int year;
    private int checkoutCount;

    public AbstractLibraryItem(String title, String ISBN, int year) {
        this.title = title;
        this.ISBN = ISBN;
        this.year = year;
        this.checkoutCount = 0;
    }

    public abstract int getLoanPeriodDays();

    @Override
    public int compareTo(AbstractLibraryItem other) {
        return this.title.compareTo(other.title);
    }

    @Override
    public String toString() {
        return "Title: " + title
                + " Year: " + year
                + " ISBN: " + ISBN
                + " Checked out: " + checkoutCount + " times. "
                + " Loan period: " + getLoanPeriodDays() + " days";
    }
}
