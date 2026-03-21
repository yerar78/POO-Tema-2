package com.gerardosystem.app.Controller;

import com.gerardosystem.app.entity.Tienda;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private ListView<Tienda> lvDatos;

    @FXML
    private TextField tfDescripcion;

    @FXML
    private TextField tfPrecio;

    @FXML
    private TextField tfProductos;

    @FXML
    void onAgregar(ActionEvent event) {
        String producto = tfProductos.getText();
        String descripcion = tfDescripcion.getText();
        double precio = Double.parseDouble(tfPrecio.getText());

        Tienda tienda = new Tienda(producto, descripcion, precio);
        lvDatos.getItems().add(tienda);
        tfProductos.clear();
        tfDescripcion.clear();
        tfPrecio.clear();
        


    }

}
