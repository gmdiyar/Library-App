module project.library_app {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires eu.hansolo.tilesfx;

    opens project.library_app to javafx.fxml;
    exports project.library_app;
    exports project.library_app.Controllers;
    opens project.library_app.Controllers to javafx.fxml;
    exports project.library_app.App;
    opens project.library_app.App to javafx.fxml;
    exports project.library_app.App.Cache;
    opens project.library_app.App.Cache to javafx.fxml;
    exports project.library_app.App.Medias;
    opens project.library_app.App.Medias to javafx.fxml;
}