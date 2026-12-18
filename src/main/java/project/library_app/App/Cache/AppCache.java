package project.library_app.App.Cache;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import project.library_app.App.Checkout.CheckoutRecord;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Exceptions.InvalidISBNException;
import project.library_app.App.Medias.*;
import project.library_app.Required.BST;
import project.library_app.Required.MyHashMap;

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

    private static final ObservableList<LibraryItem> CATALOG = FXCollections.observableArrayList();
    public static ObservableList<LibraryItem> getCatalog() { return CATALOG; }

    // Both indexes hold the same catalog, BST by title and hash map by ISBN
    private static final BST<LibraryItem> TITLE_INDEX = new BST<>();
    public static BST<LibraryItem> getTitleIndex() { return TITLE_INDEX; }

    private static final MyHashMap<String, LibraryItem> ISBN_INDEX = new MyHashMap<>();
    public static MyHashMap<String, LibraryItem> getIsbnIndex() { return ISBN_INDEX; }

    // Checks book ISBNs, then adds the item to the catalog and both indexes
    public static void addToCatalog(LibraryItem item) {
        int length = item.getIsbn().length();
        if (item instanceof Book && length != 10 && length != 13) {
            throw new InvalidISBNException("ISBN must be 10 or 13 digits: " + item.getIsbn());
        }
        CATALOG.add(item);
        TITLE_INDEX.insert(item);
        ISBN_INDEX.put(item.getIsbn(), item);
    }

    private static final ObservableList<CheckoutRecord> LOANS = FXCollections.observableArrayList();
    public static ObservableList<CheckoutRecord> getLoans() { return LOANS; }
}
