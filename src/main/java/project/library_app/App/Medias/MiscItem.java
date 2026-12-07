package project.library_app.App.Medias;

public class MiscItem extends LibraryItem{

    private final String type;

    public MiscItem(String title, String isbn, int year, String type) {
        super(title, isbn, year);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public int getLoanPeriodDays() {
        return 10;
    }
}
