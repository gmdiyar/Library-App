package project.library_app.App;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import project.library_app.Required.CatalogLoader;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        CatalogLoader.load("catalog.csv");

        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("/project/library_app/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
        stage.setTitle("Library Manager");
        stage.setScene(scene);
        stage.show();
    }
}
