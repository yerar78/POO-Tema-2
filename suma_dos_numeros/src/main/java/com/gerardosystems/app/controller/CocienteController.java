package com.gerardosystems.app.controller;

import javafx.animation.PauseTransition;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CocienteController {

    @FXML
    private Label lblResultado;

    @FXML
    private TextField tfNumero1;

    @FXML
    private TextField tfNumero2;

    @FXML
    void onCociente(ActionEvent event) {
        int n1 = Integer.parseInt(tfNumero1.getText());
        int n2 = Integer.parseInt(tfNumero2.getText());
        if (n2 != 0) {
            int resultado = n1 / n2;
            lblResultado.setText("Resultado: " + resultado);
            {
                // Limpiar el resultado después de 3 segundos
                PauseTransition pause = new PauseTransition(javafx.util.Duration.seconds(3));
                pause.setOnFinished(e -> lblResultado.setText(""));
                pause.play();
            }
        } else {
            lblResultado.setText("Error: División por cero no permitida");

        }
    }

    @FXML
    void onRegresar(ActionEvent event)  throws java.io.IOException {
        com.gerardosystems.app.App.setRoot("menu");

    }

}
