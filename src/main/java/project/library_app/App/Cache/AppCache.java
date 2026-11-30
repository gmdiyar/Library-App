package project.library_app.App.Cache;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import project.library_app.App.Author;

public class AppCache {
    private static final ObservableList<Author> AUTHORS = FXCollections.observableArrayList();
    public static ObservableList<Author> getAuthors() { return AUTHORS; }
}
