module com.gerardosystem.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.logging;
    requires java.desktop;

    opens com.gerardosystem.app to javafx.fxml;
    exports com.gerardosystem.app;
    exports com.gerardosystem.app.Controller;
    opens com.gerardosystem.app.Controller to javafx.fxml;
    exports com.gerardosystem.app.entity;
    opens com.gerardosystem.app.entity to javafx.fxml;
}
