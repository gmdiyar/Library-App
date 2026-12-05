package project.library_app.App.Cache;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Medias.*;

public class AppCache {
    private static final ObservableList<Author> AUTHORS = FXCollections.observableArrayList();
    public static ObservableList<Author> getAuthors() { return AUTHORS; }

    private static final ObservableList<Book> BOOKS = FXCollections.observableArrayList();
    public static ObservableList<Book> getBooks() { return BOOKS; }

    private static final ObservableList<DVD> DVDS = FXCollections.observableArrayList();
    public static ObservableList<DVD> getDVDs() { return DVDS; }

    private static final ObservableList<AudioBook> AUDIOBOOKS = FXCollections.observableArrayList();
    public static ObservableList<AudioBook> getAudiobooks() { return AUDIOBOOKS; }

    private static final ObservableList<MiscItem> MISCITEMS = FXCollections.observableArrayList();
    public static ObservableList<MiscItem> getMiscitems() { return MISCITEMS; }

    private static final ObservableList<Patron> PATRONS = FXCollections.observableArrayList();
    public static ObservableList<Patron> getPatrons() { return PATRONS; }
}
