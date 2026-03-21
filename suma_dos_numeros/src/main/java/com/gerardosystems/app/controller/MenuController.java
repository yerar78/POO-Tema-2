package com.gerardosystems.app.controller;

import java.io.IOException;

import com.gerardosystems.app.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MenuController {

    @FXML
    void onVentanaCociente(ActionEvent event) throws IOException {
        App.setRoot("cociente");
    }

    @FXML
    void onVentanaProducto(ActionEvent event) throws IOException {
        App.setRoot("producto");
    }

    @FXML
    void onVentanaRestar(ActionEvent event) throws IOException {
        App.setRoot("restar");
    }
    
    @FXML
    void onVentanaSumar(ActionEvent event) throws IOException {
        App.setRoot("sumar");

    }

}
