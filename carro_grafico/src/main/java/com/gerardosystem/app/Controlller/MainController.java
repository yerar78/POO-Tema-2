package com.gerardosystem.app.Controlller;

import com.gerardosystem.app.entity.Carro;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private ListView<Carro> lvDatos;

    @FXML
    private TextField tfColor;

    @FXML
    private TextField tfMarca;

    @FXML
    private TextField tfModelo;

    @FXML
    void onAgregar(ActionEvent event) {
        String marca = tfMarca.getText();
        String modelo = tfModelo.getText();
        String color = tfColor.getText();
        Carro carro = new Carro();
        carro.setMarca(marca);
        carro.setModelo(modelo);
        carro.setColor(color);
        System.out.println(carro);
        lvDatos.getItems().add(carro);


    }
    


    @FXML
    private void initialize() {
        // Hint: initialize() will be called when the associated FXML has been completely loaded.
    }
}
