package project.library_app.Controllers;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import project.library_app.App.Checkout.CheckoutLogic;
import project.library_app.App.Checkout.CheckoutRecord;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Checkout.RegisterPatron;
import project.library_app.App.Exceptions.ItemNotAvailableException;
import project.library_app.App.Exceptions.LibraryException;
import project.library_app.App.Medias.*;
import project.library_app.App.Cache.AppCache;
import project.library_app.App.LeftPanelPopulator;
import project.library_app.App.TestDataLoader;
import project.library_app.Required.CatalogSort;
import project.library_app.Required.FollowUpQueue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainController {

    // Checkout UI controller references
    @FXML
    public ComboBox<Patron> patronItemBox;
    @FXML
    public ComboBox<LibraryItem> checkoutItemBox;
    @FXML
    private Button checkoutButton;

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
    private TableColumn<Book, String> booksIdColumn;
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
    private TableColumn<DVD, String> dvdIdColumn;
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
    private TableColumn<AudioBook, String> audiobookIdColumn;
    @FXML
    private TableColumn<AudioBook, Integer> audiobookUnitsColumn;

    // MISC TABLE
    @FXML
    private TableView<MiscItem> miscTable;
    @FXML
    private TableColumn<MiscItem, String> miscTitleColumn;
    @FXML
    private TableColumn<MiscItem, String> miscIdColumn;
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

    // patron register labels
    @FXML
    private TextField patronFirstField;
    @FXML
    private TextField patronLastField;
    @FXML
    private TextField patronAgeField;

    // OUTGOING LOANS - BOOKS
    @FXML
    private TableView<CheckoutRecord> loanBooksTable;
    @FXML
    private TableColumn<CheckoutRecord, String> loanBooksTitleColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanBooksIsbnColumn;
    @FXML
    private TableColumn<CheckoutRecord, Integer> loanBooksYearColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanBooksDueColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanBooksAuthorColumn;

    // OUTGOING LOANS - DVDS
    @FXML
    private TableView<CheckoutRecord> loanDvdsTable;
    @FXML
    private TableColumn<CheckoutRecord, String> loanDvdsTitleColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanDvdsIdColumn;
    @FXML
    private TableColumn<CheckoutRecord, Integer> loanDvdsYearColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanDvdsDueColumn;

    // OUTGOING LOANS - DIGITAL MEDIA
    @FXML
    private TableView<CheckoutRecord> loanAudioTable;
    @FXML
    private TableColumn<CheckoutRecord, String> loanAudioTypeColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanAudioTitleColumn;
    @FXML
    private TableColumn<CheckoutRecord, Integer> loanAudioYearColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanAudioIdColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanAudioDueColumn;

    // OUTGOING LOANS - MISC
    @FXML
    private TableView<CheckoutRecord> loanMiscTable;
    @FXML
    private TableColumn<CheckoutRecord, String> loanMiscTitleColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanMiscIdColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanMiscTypeColumn;
    @FXML
    private TableColumn<CheckoutRecord, String> loanMiscDueColumn;

    // CHECKOUTS TAB (right menu)
    @FXML
    private ComboBox<Patron> loansPatronBox;
    @FXML
    private ListView<CheckoutRecord> patronLoansList;
    @FXML
    private Button returnButton;
    @FXML
    private Button followUpButton;
    @FXML
    private Button loadTestDataButton;
    @FXML
    private Button sortCatalogButton;
    @FXML
    private ChoiceBox<String> sortAlgorithmBox;
    @FXML
    private ChoiceBox<String> sortKeyBox;
    @FXML
    private TextField searchTitleField;
    @FXML
    private Button searchTitleButton;
    @FXML
    private Label searchResultLabel;

    @FXML
    public void initialize() {

        // Books data listeners
        booksTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        booksIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getIsbn()));
        booksYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getYear()));
        booksUnitsColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getUnitsLent()));
        booksAuthorColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getAuthor()));
        booksTable.setItems(AppCache.getBooks());

        // DVDs data listeners
        dvdsTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        dvdIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getIsbn()));
        dvdYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getYear()));
        dvdUnitsColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getUnitsLent()));
        dvdsTable.setItems(AppCache.getDVDs());

        // Audiobook data listeners
        audiobookTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        audiobookYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getYear()));
        audiobookNarratorColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNarrator()));
        audiobookIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getIsbn()));
        audiobookUnitsColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getUnitsLent()));
        audiobooksTable.setItems(AppCache.getAudiobooks());

        // Misc items data listeners
        miscTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTitle()));
        miscTypeColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getType()));
        miscIdColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getIsbn()));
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

        // Outgoing loans data listeners (each table shows the loans of one item type)
        loanBooksTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getTitle()));
        loanBooksIsbnColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getIsbn()));
        loanBooksYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getItem().getYear()));
        loanBooksDueColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(timeRemaining(c.getValue())));
        loanBooksAuthorColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(((Book) c.getValue().getItem()).getAuthor()));
        loanBooksTable.setItems(AppCache.getLoans().filtered(r -> r.getItem() instanceof Book));

        loanDvdsTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getTitle()));
        loanDvdsIdColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getIsbn()));
        loanDvdsYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getItem().getYear()));
        loanDvdsDueColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(timeRemaining(c.getValue())));
        loanDvdsTable.setItems(AppCache.getLoans().filtered(r -> r.getItem() instanceof DVD));

        loanAudioTypeColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper("Audiobook"));
        loanAudioTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getTitle()));
        loanAudioYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getItem().getYear()));
        loanAudioIdColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getIsbn()));
        loanAudioDueColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(timeRemaining(c.getValue())));
        loanAudioTable.setItems(AppCache.getLoans().filtered(r -> r.getItem() instanceof AudioBook));

        loanMiscTitleColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getTitle()));
        loanMiscIdColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getItem().getIsbn()));
        loanMiscTypeColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(((MiscItem) c.getValue().getItem()).getType()));
        loanMiscDueColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(timeRemaining(c.getValue())));
        loanMiscTable.setItems(AppCache.getLoans().filtered(r -> r.getItem() instanceof MiscItem));

        // Other UI data initiation stuff
        itemChoiceBox.setValue("Select Media Type");
        itemChoiceBox.getItems().addAll("Author", "Book", "DVD", "Audio Media", "Other Media");
        itemChoiceBox.setOnAction(e -> onTypeChange());

        // Shared by both patron dropdowns
        StringConverter<Patron> patronConverter = new StringConverter<>() {
            @Override
            public String toString(Patron p) {
                return p == null ? "" : p.getFirstName() + " " + p.getLastName() + " (" + p.getId() + ")";
            }
            @Override
            public Patron fromString(String s) { return null; }
        };

        // Checkout Item tab (left menu)
        patronItemBox.setPromptText("Patron");
        patronItemBox.setItems(AppCache.getPatrons());
        patronItemBox.setConverter(patronConverter);

        checkoutItemBox.setPromptText("Item");
        checkoutItemBox.setItems(AppCache.getCatalog());
        checkoutItemBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(LibraryItem i) {
                return i == null ? "" : i.getTitle() + " (" + i.getIsbn() + ")";
            }
            @Override
            public LibraryItem fromString(String s) { return null; }
        });

        checkoutButton.setOnAction(e -> {
            Patron patron = patronItemBox.getValue();
            LibraryItem item = checkoutItemBox.getValue();
            if (patron == null || item == null) {
                System.out.println("Select a patron and an item first.");
                return;
            }
            try {
                CheckoutRecord record = CheckoutLogic.checkout(patron, item, LocalDate.now());
                System.out.println("Checked out: " + record);
                refreshTables();
            } catch (ItemNotAvailableException ex) {
                try {
                    CheckoutLogic.placeHold(patron, item);
                    System.out.println(ex.getMessage() + " Hold placed. Queue: " + item.getHolds());
                } catch (LibraryException holdEx) {
                    System.out.println("Hold failed: " + holdEx.getMessage());
                }
            } catch (LibraryException ex) {
                System.out.println("Checkout failed: " + ex.getMessage());
            }
        });

        // Checkouts tab (right menu)
        loansPatronBox.setPromptText("Patron");
        loansPatronBox.setItems(AppCache.getPatrons());
        loansPatronBox.setConverter(patronConverter);
        loansPatronBox.setOnAction(e -> {
            Patron patron = loansPatronBox.getValue();
            patronLoansList.setItems(AppCache.getLoans().filtered(r -> r.getPatron() == patron));
        });

        patronLoansList.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(CheckoutRecord r, boolean empty) {
                super.updateItem(r, empty);
                setText(empty || r == null ? null : r.getItem().getTitle() + " - " + timeRemaining(r));
            }
        });

        returnButton.setOnAction(e -> {
            CheckoutRecord record = patronLoansList.getSelectionModel().getSelectedItem();
            if (record == null) {
                System.out.println("Select a loan to return first.");
                return;
            }
            CheckoutRecord next = CheckoutLogic.returnItem(record);
            System.out.println("Returned: " + record);
            if (next != null) System.out.println("Passed to next in queue: " + next);
            refreshTables();
        });

        followUpButton.setOnAction(e -> FollowUpQueue.print(AppCache.getLoans()));

        loadTestDataButton.setOnAction(e -> {
            TestDataLoader.load();
            refreshTables();
            loadTestDataButton.setDisable(true);
        });

        sortAlgorithmBox.getItems().addAll("Bubble Sort", "Merge Sort");
        sortAlgorithmBox.setValue("Merge Sort");
        sortKeyBox.getItems().addAll("Title", "Checkout Count");
        sortKeyBox.setValue("Title");
        sortCatalogButton.setOnAction(e -> sortCatalogs());
        searchTitleButton.setOnAction(e -> searchByTitle());
        searchTitleField.setOnAction(e -> searchByTitle());

        registerPatronButton.setOnAction(e -> {
            try {
                int age = Integer.parseInt(patronAgeField.getText().trim());
                RegisterPatron.register(patronFirstField.getText(), patronLastField.getText(), age);
            } catch (NumberFormatException ex) {
                System.out.println("Age must be a number: " + ex);
            }
        });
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

    private void sortCatalogs() {
        boolean bubble = sortAlgorithmBox.getValue().equals("Bubble Sort");
        Comparator<LibraryItem> order = sortKeyBox.getValue().equals("Title")
                ? CatalogSort.BY_TITLE : CatalogSort.BY_CHECKOUT_COUNT;

        sortList(AppCache.getCatalog(), order, bubble);
        sortList(AppCache.getBooks(), order, bubble);
        sortList(AppCache.getDVDs(), order, bubble);
        sortList(AppCache.getAudiobooks(), order, bubble);
        sortList(AppCache.getMiscitems(), order, bubble);
        System.out.println("Catalog sorted by " + sortKeyBox.getValue() + " using " + sortAlgorithmBox.getValue() + ".");
    }

    private static <T extends LibraryItem> void sortList(ObservableList<T> list, Comparator<LibraryItem> order, boolean bubble) {
        List<T> sorted;
        if (bubble) {
            sorted = new ArrayList<>(list);
            CatalogSort.bubbleSort(sorted, order);
        } else {
            sorted = CatalogSort.mergeSort(list, order);
        }
        list.setAll(sorted);
    }

    private void searchByTitle() {
        String title = searchTitleField.getText().trim();
        List<LibraryItem> byTitle = CatalogSort.mergeSort(AppCache.getCatalog(), CatalogSort.BY_TITLE);
        LibraryItem found = CatalogSort.binarySearchByTitle(byTitle, title);
        String result = found == null ? "No item titled \"" + title + "\"." : found.toString();
        searchResultLabel.setText(result);
        System.out.println("Binary search for \"" + title + "\": " + result);
    }

    private static String timeRemaining(CheckoutRecord record) {
        long days = record.getDaysUntilDue();
        return days >= 0 ? days + " days" : -days + " days overdue";
    }

    private void refreshTables() {
        booksTable.refresh();
        dvdsTable.refresh();
        audiobooksTable.refresh();
        miscTable.refresh();
        patronsTable.refresh();
    }
}
