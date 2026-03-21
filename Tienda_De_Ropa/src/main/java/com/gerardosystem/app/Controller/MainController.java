package com.gerardosystem.app.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfColor;

    @FXML
    private TextField tfRopa;

    @FXML
    private TextField tfTalla;

    @FXML
    void onAgregar(ActionEvent event) {
        String ropa = tfRopa.getText();
        String color = tfColor.getText();  
        String talla = tfTalla.getText();
        String datos = "Ropa: " + ropa + ", Color: " + color + ", Talla: " + talla;
        lvDatos.getItems().add(datos);
        tfRopa.clear();
        tfColor.clear();
        tfTalla.clear();



    }

}
