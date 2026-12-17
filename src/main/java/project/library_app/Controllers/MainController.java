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
import project.library_app.App.Exceptions.LibraryException;
import project.library_app.App.Medias.*;
import project.library_app.App.Cache.AppCache;
import project.library_app.App.LeftPanelPopulator;
import project.library_app.App.TestDataLoader;
import project.library_app.Required.CatalogReports;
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
    private Button searchBstButton;
    @FXML
    private Button searchPrefixButton;
    @FXML
    private Button inorderButton;
    @FXML
    private TextField searchIsbnField;
    @FXML
    private Button searchIsbnButton;
    @FXML
    private Label searchResultLabel;
    @FXML
    private Button reportsButton;
    @FXML
    private Label reportsLabel;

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

        StringConverter<Patron> patronConverter = new StringConverter<>() {
            @Override
            public String toString(Patron p) {
                return p == null ? "" : p.getFirstName() + " " + p.getLastName() + " (" + p.getId() + ")";
            }
            @Override
            public Patron fromString(String s) { return null; }
        };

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

        checkoutButton.setOnAction(e -> checkoutItem());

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
                if (empty) {
                    setText("");
                } else {
                    setText(r.getItem().getTitle() + " - " + timeRemaining(r));
                }
            }
        });

        returnButton.setOnAction(e -> returnItem());

        followUpButton.setOnAction(e -> FollowUpQueue.print(AppCache.getLoans()));

        loadTestDataButton.setOnAction(e -> {
            loadTestDataButton.setDisable(true);
            TestDataLoader.load();
            refreshTables();
        });

        sortAlgorithmBox.getItems().addAll("Bubble Sort", "Merge Sort");
        sortAlgorithmBox.setValue("Merge Sort");
        sortKeyBox.getItems().addAll("Title", "Checkout Count");
        sortKeyBox.setValue("Title");
        sortCatalogButton.setOnAction(e -> sortCatalogs());
        searchTitleButton.setOnAction(e -> searchByTitle());
        searchTitleField.setOnAction(e -> searchByTitle());
        searchBstButton.setOnAction(e -> searchBST());
        searchPrefixButton.setOnAction(e -> searchByPrefix());
        inorderButton.setOnAction(e -> printInorder());
        searchIsbnButton.setOnAction(e -> searchByIsbn());
        searchIsbnField.setOnAction(e -> searchByIsbn());

        reportsButton.setOnAction(e -> {
            CatalogReports.printReports();
            reportsLabel.setText("Reports printed. See the console.");
        });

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

    private void checkoutItem() {
        Patron patron = patronItemBox.getValue();
        LibraryItem item = checkoutItemBox.getValue();

        if (patron == null || item == null) {
            System.out.println("Select a patron and an item first.");
            return;
        }

        try {
            if (CheckoutLogic.findLoan(item) == null) {
                System.out.println("Checked out: " + CheckoutLogic.checkout(patron, item, LocalDate.now()));
            } else {
                CheckoutLogic.placeHold(patron, item);
                System.out.println("Item is out, hold placed: " + item.getHolds());
            }
        } catch (LibraryException ex) {
            System.out.println("Error, checkout failed: " + ex);
        }
        refreshTables();
    }

    private void returnItem() {
        CheckoutRecord record = patronLoansList.getSelectionModel().getSelectedItem();

        if (record == null) {
            System.out.println("Select a loan to return first.");
            return;
        }

        CheckoutRecord next = CheckoutLogic.returnItem(record);
        System.out.println("Returned: " + record);
        if (next != null) {
            System.out.println("Passed to next in queue: " + next);
        }
        refreshTables();
    }

    private void sortCatalogs() {
        sortList(AppCache.getCatalog());
        sortList(AppCache.getBooks());
        sortList(AppCache.getDVDs());
        sortList(AppCache.getAudiobooks());
        sortList(AppCache.getMiscitems());
        System.out.println("Catalog sorted by " + sortKeyBox.getValue() + " using " + sortAlgorithmBox.getValue());
    }

    private <T extends LibraryItem> void sortList(ObservableList<T> list) {
        Comparator<LibraryItem> comparator = CatalogSort.BY_TITLE;
        if (sortKeyBox.getValue().equals("Checkout Count")) {
            comparator = CatalogSort.BY_CHECKOUT_COUNT;
        }

        List<T> sorted = new ArrayList<>(list);
        if (sortAlgorithmBox.getValue().equals("Bubble Sort")) {
            CatalogSort.bubbleSort(sorted, comparator);
        } else {
            CatalogSort.mergeSort(sorted, comparator);
        }
        list.setAll(sorted);
    }

    private void searchByTitle() {
        List<LibraryItem> sorted = new ArrayList<>(AppCache.getCatalog());
        CatalogSort.mergeSort(sorted, CatalogSort.BY_TITLE);
        showResult(CatalogSort.binarySearch(sorted, searchTitleField.getText().trim()));
    }

    private void searchBST() {
        LibraryItem target = new MiscItem(searchTitleField.getText().trim(), "", 0, "");
        showResult(AppCache.getTitleIndex().search(target));
    }

    private void searchByPrefix() {
        List<LibraryItem> sorted = new ArrayList<>(AppCache.getCatalog());
        CatalogSort.mergeSort(sorted, CatalogSort.BY_TITLE);

        List<LibraryItem> results = new ArrayList<>();
        CatalogSort.prefixSearch(sorted, searchTitleField.getText().trim(), 0, results);

        String text = "Titles found: " + results.size();
        for (LibraryItem item : results) {
            text = text + "\n" + item.getTitle();
        }
        searchResultLabel.setText(text);
        System.out.println(text);
    }

    private void searchByIsbn() {
        showResult(AppCache.getIsbnIndex().get(searchIsbnField.getText().trim()));
    }

    private void showResult(LibraryItem item) {
        String text = "Item not found";
        if (item != null) {
            text = item.toString();
        }
        searchResultLabel.setText(text);
        System.out.println(text);
    }

    private void printInorder() {
        for (LibraryItem item : AppCache.getTitleIndex().inorder()) {
            System.out.println(item.getTitle());
        }
    }

    private String timeRemaining(CheckoutRecord record) {
        long days = record.getDaysUntilDue();
        if (days < 0) {
            return -days + " days overdue";
        }
        return days + " days";
    }

    private void refreshTables() {
        booksTable.refresh();
        dvdsTable.refresh();
        audiobooksTable.refresh();
        miscTable.refresh();
        patronsTable.refresh();
    }
}
