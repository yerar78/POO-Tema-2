package com.gerardosystem.app.Controller;

import com.gerardosystem.app.entity.Producto;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private ListView<Producto> lvDatos;

    @FXML
    private TextField tfPrecio;

    @FXML
    private TextField tfProducto;

    @FXML
    void onAgregar(ActionEvent event) {
            String nombre = tfProducto.getText();
            double precio = Double.parseDouble(tfPrecio.getText());
            Producto producto = new Producto();
            producto.setNombre(nombre);
            producto.setPrecio(precio);
            lvDatos.getItems().add(producto);
            tfProducto.clear();
            tfPrecio.clear();

            



    }

}
