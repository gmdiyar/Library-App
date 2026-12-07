package project.library_app.App.Medias;

public class AudioBook extends LibraryItem implements Renewable {

    private final String narrator;

    public AudioBook(String title, String isbn, int year, String narrator) {
        super(title, isbn, year);
        this.narrator = narrator;
    }

    public String getNarrator() {
        return narrator;
    }

    @Override
    public int getLoanPeriodDays() {
        return 14;
    }

    @Override
    public boolean renew() {
        return true;
    }
}
