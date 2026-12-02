package project.library_app.App.Medias;

public class MiscItem extends AbstractLibraryItem{

    private final String type;

    public MiscItem(String title, int id, int year, String type) {
        super(title, id, year);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public int getLoanPeriodDays() {
        return 0;
    }
}
