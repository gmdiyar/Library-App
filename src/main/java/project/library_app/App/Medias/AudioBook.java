package project.library_app.App.Medias;

public class AudioBook extends AbstractLibraryItem{

    private final String narrator;

    public AudioBook(String title, int id, int year, String narrator) {
        super(title, id, year);
        this.narrator = narrator;
    }

    public String getNarrator() {
        return narrator;
    }

    @Override
    public int getLoanPeriodDays() {
        return 0;
    }
}
