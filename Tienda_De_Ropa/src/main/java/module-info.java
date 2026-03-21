module com.gerardosystem.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.desktop;
    requires java.logging;

    opens com.gerardosystem.app to javafx.fxml;
    exports com.gerardosystem.app;
    exports com.gerardosystem.app.Controller;
    opens com.gerardosystem.app.Controller to javafx.fxml;
}
