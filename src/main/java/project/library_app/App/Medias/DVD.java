package project.library_app.App.Medias;

public class DVD extends AbstractLibraryItem {

    private final int runTime;

    public DVD(String title, int id, int year, int runTime) {
        super(title, id, year);
        this.runTime = runTime;
    }

    public int getRunTime() {
        return runTime;
    }

    @Override
    public int getLoanPeriodDays() {
        return 0;
    }
}
