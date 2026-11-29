package project.library_app.App;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import project.library_app.Controllers.MainController;
import project.library_app.App.MediaEntryLogic;

public class LeftPanelPopulator {

    public static void populateForBook(VBox vbox) {
        System.out.println("populating left panel for new book entry...");

        vbox.getChildren().clear();

        TextField title = new TextField();
        TextField ISBN = new TextField();
        TextField year = new TextField();
        Button submit = new Button("Add");

        title.setPromptText("Title");
        ISBN.setPromptText("ISBN");
        year.setPromptText("Year");

        submit.setOnAction(e -> {
            try {
                int yearValue = Integer.parseInt(year.getText());
                MediaEntryLogic.newBook(title.getText(), ISBN.getText(), yearValue);
            } catch (NumberFormatException ex) {
                System.out.println("Bad number format for year field: " + ex);
            }
        });

        vbox.getChildren().addAll(title, ISBN, year, submit);
    }

    public static void populateForDVD(VBox vbox) {
        System.out.println("populating left panel for new DVD entry...");

        vbox.getChildren().clear();

        TextField title = new TextField();
        TextField year = new TextField();
        Button submit = new Button("Add");

        title.setPromptText("Title");
        year.setPromptText("Year");

        vbox.getChildren().addAll(title, year, submit);
    }

    public static void populateForAudio(VBox vbox) {
        System.out.println("populating left panel for new audio media entry...");

        vbox.getChildren().clear();

        TextField title = new TextField();
        TextField year = new TextField();
        Button submit = new Button("Add");

        title.setPromptText("Title");
        year.setPromptText("Year");

        vbox.getChildren().addAll(title, year, submit);
    }

    public static void populateForOther(VBox vbox) {
        System.out.println("populating left panel for misc media entry...");

        vbox.getChildren().clear();

        TextField title = new TextField();
        TextField type = new TextField();
        TextField year = new TextField();
        Button submit = new Button("Add");

        title.setPromptText("Title");
        type.setPromptText("Type");
        year.setPromptText("Year");

        vbox.getChildren().addAll(title, type, year, submit);
    }

}
