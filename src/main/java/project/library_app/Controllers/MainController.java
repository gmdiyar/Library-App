package project.library_app.Controllers;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Medias.*;
import project.library_app.App.Cache.AppCache;
import project.library_app.App.LeftPanelPopulator;

public class MainController {

    // Checkout UI controller references
    @FXML
    public ChoiceBox<String> patronItemChoiceBox;
    @FXML
    public ChoiceBox<String> checkoutItemChoiceBox;

    // Choice box for adding media and vbox reference for populating left menu
    @FXML
    private ChoiceBox<String> itemChoiceBox;
    @FXML
    private VBox innerLeftVBOX;

    //AUTHORS TABLE
    @FXML
    private TableView<Author> authorsTable;
    @FXML
    private TableColumn<Author, String> authorNameColumn;
    @FXML
    private TableColumn<Author, Integer> authorBirthYearColumn;

    //BOOKS TABLE
    @FXML
    private TableView<Book> booksTable;
    @FXML
    private TableColumn<Book, String> booksTitleColumn;
    @FXML
    private TableColumn<Book, Integer> booksIdColumn;
    @FXML
    private TableColumn<Book, Integer> booksYearColumn;
    @FXML
    private TableColumn<Book, Integer> booksUnitsColumn;
    @FXML
    private TableColumn<Book, String> booksAuthorColumn;

    // DVDS TABLE
    @FXML
    private TableView<DVD> dvdsTable;
    @FXML
    private TableColumn<DVD, String> dvdsTitleColumn;
    @FXML
    private TableColumn<DVD, Integer> dvdIdColumn;
    @FXML
    private TableColumn<DVD, Integer> dvdYearColumn;
    @FXML
    private TableColumn<DVD, Integer> dvdUnitsColumn;

    // AUDIOBOOKS TABLE
    @FXML
    private TableView<AudioBook> audiobooksTable;
    @FXML
    private TableColumn<AudioBook, String> audiobookTitleColumn;
    @FXML
    private TableColumn<AudioBook, Integer> audiobookYearColumn;
    @FXML
    private TableColumn<AudioBook, String> audiobookNarratorColumn;
    @FXML
    private TableColumn<AudioBook, Integer> audiobookIdColumn;
    @FXML
    private TableColumn<AudioBook, Integer> audiobookUnitsColumn;

    // MISC TABLE
    @FXML
    private TableView<MiscItem> miscTable;
    @FXML
    private TableColumn<MiscItem, String> miscTitleColumn;
    @FXML
    private TableColumn<MiscItem, Integer> miscIdColumn;
    @FXML
    private TableColumn<MiscItem, String> miscTypeColumn;
    @FXML
    private TableColumn<MiscItem, Integer> miscUnitsColumn;

    // PATRONS TABLE
    @FXML
    TableView<Patron> patronsTable;
    @FXML
    TableColumn<Patron, String> patronsFirstnameColumn;
    @FXML
    TableColumn<Patron, String> patronsLastnameColumn;
    @FXML
    TableColumn<Patron, Integer> patronsIdColumn;
    @FXML
    TableColumn<Patron, Integer> patronsAgeColumn;
    @FXML
    TableColumn<Patron, Integer> patronsItemCount;
    @FXML
    Button registerPatronButton;

    @FXML
    public void initialize() {

        // Books data listeners
        booksTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        booksIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));
        booksYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getYear()));
        booksUnitsColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getUnitsLent()));
        booksAuthorColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getAuthor()));
        booksTable.setItems(AppCache.getBooks());

        // DVDs data listeners
        dvdsTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        dvdIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));
        dvdYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getYear()));
        dvdUnitsColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getUnitsLent()));
        dvdsTable.setItems(AppCache.getDVDs());

        // Audiobook data listeners
        audiobookTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        audiobookYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getYear()));
        audiobookNarratorColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNarrator()));
        audiobookIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));
        audiobookUnitsColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getUnitsLent()));
        audiobooksTable.setItems(AppCache.getAudiobooks());

        // Misc items data listeners
        miscTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        miscTypeColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getType()));
        miscIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));
        miscUnitsColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getUnitsLent()));
        miscTable.setItems(AppCache.getMiscitems());

        // Authors data listeners
        authorNameColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getName()));
        authorBirthYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getBirthYear()));
        authorsTable.setItems(AppCache.getAuthors());

        // Patrons data listeners
        patronsLastnameColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getLastName()));
        patronsFirstnameColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getFirstName()));
        patronsAgeColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getAge()));
        patronsIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));
        patronsItemCount.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getItemCount()));
        patronsTable.setItems(AppCache.getPatrons());

        // Other UI data initiation stuff
        itemChoiceBox.setValue("Select Media Type");
        itemChoiceBox.getItems().addAll("Author", "Book", "DVD", "Audio Media", "Other Media");
        itemChoiceBox.setOnAction(e -> onTypeChange());

        patronItemChoiceBox.setValue("Patron");
        checkoutItemChoiceBox.setValue("Item");
        // todo
        // registerPatronButton.setOnAction();
    }

    @FXML
    public void onTypeChange() {
        String type = itemChoiceBox.getValue();

        switch (type) {
            case "Author" -> LeftPanelPopulator.populateForAuthor(innerLeftVBOX);
            case "Book" -> LeftPanelPopulator.populateForBook(innerLeftVBOX);
            case "DVD" -> LeftPanelPopulator.populateForDVD(innerLeftVBOX);
            case "Audio Media" -> LeftPanelPopulator.populateForAudio(innerLeftVBOX);
            case "Other Media" -> LeftPanelPopulator.populateForOther(innerLeftVBOX);
        }
    }
}
