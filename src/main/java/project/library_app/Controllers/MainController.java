package project.library_app.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import project.library_app.App.LeftPanelPopulator;

public class MainController {
//    @FXML
//    private Label testField;
//
//    @FXML
//    protected void onAddItem() {
//        testField.setText("Working");
//    }

    @FXML
    private ChoiceBox<String> itemChoiceBox;

    @FXML
    private VBox leftVBOX;

    @FXML
    private VBox innerLeftVBOX;

    @FXML
    public void initialize() {
        itemChoiceBox.setValue("Select Media Type");
        itemChoiceBox.getItems().addAll("Book", "DVD", "Audio Media", "Other Media");
        itemChoiceBox.setOnAction(e -> onTypeChange());
    }

    @FXML
    public void onTypeChange() {
        String type = itemChoiceBox.getValue();

        switch (type) {
            case "Book" -> LeftPanelPopulator.populateForBook(innerLeftVBOX);
            case "DVD" -> LeftPanelPopulator.populateForDVD(innerLeftVBOX);
            case "Audio Media" -> LeftPanelPopulator.populateForAudio(innerLeftVBOX);
            case "Other Media" -> LeftPanelPopulator.populateForOther(innerLeftVBOX);
        }
    }
}
