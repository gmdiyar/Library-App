package project.library_app.App.Medias;

public abstract class AbstractLibraryItem implements Comparable<AbstractLibraryItem>{
    private final String title;
    private final int id;
    private final int year;
    private int checkoutCount;

    public AbstractLibraryItem(String title, int id, int year) {
        this.title = title;
        this.id = id;
        this.year = year;
        this.checkoutCount = 0;
    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public int getUnitsLent() {
        return checkoutCount;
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
                + " id: " + id
                + " Checked out: " + checkoutCount + " times. "
                + " Loan period: " + getLoanPeriodDays() + " days";
    }
}
