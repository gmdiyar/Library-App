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
    public void initialize() {
        itemChoiceBox.setValue("Select Media Type");
        itemChoiceBox.getItems().addAll("Book", "DVD", "Audio Media", "Other Media");
        itemChoiceBox.setOnAction(e -> onTypeChange());
    }

    @FXML
    public void onTypeChange() {
        String type = itemChoiceBox.getValue();

        switch (type) {
            case "Book" -> LeftPanelPopulator.populateForBook(leftVBOX);
            case "DVD" -> LeftPanelPopulator.populateForDVD(leftVBOX);
            case "Audio Media" -> LeftPanelPopulator.populateForAudio(leftVBOX);
            case "Other Media" -> LeftPanelPopulator.populateForOther(leftVBOX);
        }
    }
}
