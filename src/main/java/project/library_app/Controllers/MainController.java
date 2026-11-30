package project.library_app.Controllers;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import project.library_app.App.Author;
import project.library_app.App.Cache.AppCache;
import project.library_app.App.LeftPanelPopulator;

public class MainController {

    @FXML
    private ChoiceBox<String> itemChoiceBox;
    @FXML
    private VBox leftVBOX;
    @FXML
    private VBox innerLeftVBOX;
    @FXML
    private TableView<Author> authorsTable;
    @FXML
    private TableColumn<Author, String> authorNameColumn;
    @FXML
    private TableColumn<Author, Integer> authorBirthYearColumn;

    @FXML
    public void initialize() {
        authorNameColumn.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getName()));
        authorBirthYearColumn.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getBirthYear()));
        authorsTable.setItems(AppCache.getAuthors());

        itemChoiceBox.setValue("Select Media Type");
        itemChoiceBox.getItems().addAll("Author", "Book", "DVD", "Audio Media", "Other Media");
        itemChoiceBox.setOnAction(e -> onTypeChange());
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
