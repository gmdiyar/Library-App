package project.library_app.App;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import project.library_app.App.Cache.AppCache;
import project.library_app.App.Exceptions.InvalidISBNException;
import project.library_app.App.Medias.Author;

public class LeftPanelPopulator {

    public static void populateForBook(VBox vbox) {
        System.out.println("populating left panel for new book entry...");

        vbox.getChildren().clear();

        TextField title = new TextField();
        ComboBox<Author> author = new ComboBox<>();
        TextField ISBN = new TextField();
        TextField year = new TextField();
        Button submit = new Button("Add");

        title.setPromptText("Title");
        author.setPromptText("Author");
        ISBN.setPromptText("ISBN");
        year.setPromptText("Year");

        author.setItems(AppCache.getAuthors());

        author.setConverter(new StringConverter<>() {

            @Override
            public String toString(Author a) {
                return a == null ? "" : a.getName() + " (" + a.getBirthYear() + ")";}

            @Override
            public Author fromString(String s) {
                return null;}
        });

        submit.setOnAction(e -> {
            if (author.getValue() == null) {
                System.out.println("No author selected; add an author first and select it.");
                return;
            }
            try {
                int yearValue = Integer.parseInt(year.getText().trim());
                MediaEntryLogic.newBook(title.getText(), author.getValue(), ISBN.getText().trim(), yearValue);
            } catch (NumberFormatException ex) {
                System.out.println("Bad number format for year field, ensure only numbers are entered: " + ex);
            } catch (InvalidISBNException ex) {
                System.out.println("Error, book not added: " + ex);
            }
        });

        vbox.getChildren().addAll(title, author, ISBN, year, submit);
    }

    public static void populateForDVD(VBox vbox) {
        System.out.println("populating left panel for new DVD entry...");

        vbox.getChildren().clear();

        TextField title = new TextField();
        TextField year = new TextField();
        TextField runTime = new TextField();
        Button submit = new Button("Add");

        title.setPromptText("Title");
        year.setPromptText("Year");
        runTime.setPromptText("Runtime");

        submit.setOnAction(e -> {
            try {
                int yearValue = Integer.parseInt(year.getText().trim());
                int runTimeValue = Integer.parseInt(runTime.getText().trim());
                MediaEntryLogic.newDVD(title.getText(), yearValue, runTimeValue);
            } catch (Exception ex) {
                System.out.println("Error, exception occurred: " + ex);
            }
        });

        vbox.getChildren().addAll(title, year, runTime, submit);
    }

    public static void populateForAudio(VBox vbox) {
        System.out.println("populating left panel for new audio media entry...");

        vbox.getChildren().clear();

        TextField title = new TextField();
        TextField year = new TextField();
        TextField narrator = new TextField();
        Button submit = new Button("Add");

        title.setPromptText("Title");
        year.setPromptText("Year");
        narrator.setPromptText("Narrator");

        submit.setOnAction(e -> {
            try {
                int yearValue = Integer.parseInt(year.getText().trim());
                MediaEntryLogic.newAudio(title.getText(), yearValue, narrator.getText());
            } catch (Exception ex) {
                System.out.println("Error, exception occurred: " + ex);
            }
        });

        vbox.getChildren().addAll(title, year, narrator, submit);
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

        submit.setOnAction(e -> {
            try {
                int yearValue = Integer.parseInt(year.getText().trim());
                MediaEntryLogic.newMisc(title.getText(), type.getText(), yearValue);
            } catch (Exception ex) {
                System.out.println("Error, exception occurred: " + ex);
            }
        });

        vbox.getChildren().addAll(title, type, year, submit);
    }

    public static void populateForAuthor(VBox vbox) {
        System.out.println("populating left panel for new author entry...");

        vbox.getChildren().clear();

        TextField name = new TextField();
        TextField birthYear = new TextField();
        Button submit = new Button("Add");

        name.setPromptText("Name");
        birthYear.setPromptText("Birth year");

        submit.setOnAction(e -> {
            try {
                int yearValue = Integer.parseInt(birthYear.getText().trim());
                MediaEntryLogic.newAuthor(name.getText(), yearValue);
            } catch (Exception ex) {
                System.out.println("Error, exception occurred: " + ex);
            }
        });

        vbox.getChildren().addAll(name, birthYear, submit);
    }
}
