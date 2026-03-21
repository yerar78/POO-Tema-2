module com.gerardosystem.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.desktop;
    requires java.logging;
    requires java.sql;
    requires java.management;
    requires java.naming;
    requires java.net.http;
    requires javafx.graphics;


    opens com.gerardosystem.app to javafx.fxml;
    opens com.gerardosystem.app.controller to javafx.fxml;
    opens com.gerardosystem.app.entity to javafx.base;
    exports com.gerardosystem.app;
}
