module com.gerardosystem.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;
    requires java.base;

    opens com.gerardosystem.app to javafx.fxml;
    exports com.gerardosystem.app;
    exports com.gerardosystem.app.Controller;
    opens com.gerardosystem.app.Controller to javafx.fxml;
    exports com.gerardosystem.app.entity;
}
