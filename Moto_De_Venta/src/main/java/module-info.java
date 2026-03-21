module com.gerardosystem.app {
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;
    

    opens com.gerardosystem.app to javafx.fxml;

    exports com.gerardosystem.app;

    opens com.gerardosystem.app.Controller to javafx.fxml;

    exports com.gerardosystem.app.Controller;

    opens com.gerardosystem.app.entity to javafx.fxml;

    exports com.gerardosystem.app.entity;
}
