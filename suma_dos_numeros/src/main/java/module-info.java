module com.gerardosystems.app {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.gerardosystems.app.controller to javafx.fxml;
    opens com.gerardosystems.app to javafx.fxml;
    exports com.gerardosystems.app;
}
