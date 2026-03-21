package com.gerardosystems.app.controller;

import javafx.animation.PauseTransition;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ProductoController {

    @FXML
    private Label lblResultado;

    @FXML
    private TextField tfNumero1;

    @FXML
    private TextField tfNumero2;

    @FXML
    void onProducto(ActionEvent event) {
        try {
            double numero1 = Double.parseDouble(tfNumero1.getText());
            double numero2 = Double.parseDouble(tfNumero2.getText());
            double producto = numero1 * numero2;
            lblResultado.setText("El producto es: " + producto);
                {
                    // Limpiar el resultado después de 3 segundos
                    PauseTransition pause = new PauseTransition(javafx.util.Duration.seconds(3));
                    pause.setOnFinished(e -> lblResultado.setText(""));
                    pause.play();
                }   
        } catch (NumberFormatException e) {
            lblResultado.setText("Por favor, ingrese números válidos.");
            

        }

    }

    @FXML
    void onRegresar(ActionEvent event) throws java.io.IOException {
        com.gerardosystems.app.App.setRoot("menu");

    }

}
