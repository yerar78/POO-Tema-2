module com.gerardosystem.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.logging;

    opens com.gerardosystem.app to javafx.fxml;
    exports com.gerardosystem.app;
    exports com.gerardosystem.app.Controlller;
    opens com.gerardosystem.app.Controlller to javafx.fxml;
    exports com.gerardosystem.app.entity;

}
