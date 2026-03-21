module com.gerardosystem.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    

    opens com.gerardosystem.app to javafx.fxml;
    opens com.gerardosystem.app.controller to javafx.fxml;
    opens com.gerardosystem.app.entity to javafx.fxml;
    exports com.gerardosystem.app;
}
