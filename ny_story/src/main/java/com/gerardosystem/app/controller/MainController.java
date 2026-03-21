package com.gerardosystem.app.controller;

import com.gerardosystem.app.entity.Producto;

import javafx.util.Duration;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.input.MouseEvent;

public class MainController {
    Producto producto = new Producto();

    @FXML
    private ListView<Producto> lvDatos;

    @FXML
    private TextField tfCodigo;

    @FXML
    private TextField tfCompra;

    @FXML
    private TextField tfDescripcion;

    @FXML
    private TextField tfStock;

    @FXML
    private TextField tfVentas;

    @FXML
    void lblResultado(MouseEvent event) {

    }

    @FXML
    void onAgregar(ActionEvent event) {
        int codigo = Integer.parseInt(this.tfCodigo.getText());
        String descripcion = this.tfDescripcion.getText();
        int stock = Integer.parseInt(this.tfStock.getText());
        double compra = Double.parseDouble(this.tfCompra.getText());
        double ventas = Double.parseDouble(this.tfVentas.getText());

         producto = new Producto(codigo, descripcion, stock, compra, ventas);
        this.lvDatos.getItems().add(producto);
        this.tfCodigo.clear();
        this.tfDescripcion.clear();
        this.tfStock.clear();
        this.tfCompra.clear();
        this.tfVentas.clear();
    {
         // Limpiar el resultado después de 3 segundos
                PauseTransition pause = new PauseTransition(Duration.seconds(3));
                TextInputControl producto = null;
                pause.setOnFinished(e -> producto.setText(""));
                pause.play();
    }

    }


    @FXML
    private void initialize() {
        // Hint: initialize() will be called when the associated FXML has been completely loaded.
    }
}
