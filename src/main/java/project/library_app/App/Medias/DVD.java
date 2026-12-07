package project.library_app.App.Medias;

public class DVD extends LibraryItem {

    private final int runTime;

    public DVD(String title, String isbn, int year, int runTime) {
        super(title, isbn, year);
        this.runTime = runTime;
    }

    public int getRunTime() {
        return runTime;
    }

    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}
