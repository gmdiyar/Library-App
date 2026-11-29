package project.library_app.App;

import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import project.library_app.Controllers.MainController;

public class LeftPanelPopulator {

    public static void populateForBook(VBox vbox) {
        System.out.println("populating left panel for new book entry...");

        TextField title = new TextField();
        TextField ISBN = new TextField();
        TextField year = new TextField();

        title.setPromptText("Title");
        ISBN.setPromptText("ISBN");
        year.setPromptText("Year");

        vbox.getChildren().addAll(title, ISBN, year);
    }

    public static void populateForDVD(VBox vbox) {
        System.out.println("populating left panel for new DVD entry...");
    }

    public static void populateForAudio(VBox vbox) {
        System.out.println("populating left panel for new audio media entry...");
    }

    public static void populateForOther(VBox vbox) {
        System.out.println("populating left panel for misc media entry...");
    }

}
