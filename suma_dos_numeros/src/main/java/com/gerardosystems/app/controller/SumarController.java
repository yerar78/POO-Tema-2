package com.gerardosystems.app.controller;

import java.io.IOException;

import com.gerardosystems.app.App;

import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SumarController {

    @FXML
    private Label lblResultado;

    @FXML
    private TextField tfNumero1;
    @FXML
    private TextField tfNumero2;

    @FXML
    void onSumar(ActionEvent event) {
        try {
            if (tfNumero1.getText().isEmpty() || tfNumero2.getText().isEmpty()) {
                lblResultado.setText("Error: Ambos campos deben ser llenados.");
                return;
            }
            double n1 = Double.parseDouble(tfNumero1.getText());
            double n2 = Double.parseDouble(tfNumero2.getText());
            double resultado = n1 + n2;
            lblResultado.setText(String.valueOf(resultado));
            {
                // Limpiar el resultado después de 3 segundos
                PauseTransition pause = new PauseTransition(Duration.seconds(3));
                pause.setOnFinished(e -> lblResultado.setText(""));
                pause.play();
            }
        } catch (NumberFormatException e) {
            lblResultado.setText("Error: Ingrese numeros validos.");
        }
        
    }

    @FXML
    void onRegresar() throws IOException {
        App.setRoot("menu");
    }


    @FXML
    private void initialize() {
        // Hint: initialize() will be called when the associated FXML has been
        // completely loaded.
    }
    @Override
    public String toString() {
        return "SumarController{" +
                "lblResultado=" + lblResultado +
                ", tfNumero1=" + tfNumero1 +
                ", tfNumero2=" + tfNumero2 +
                '}';
    }
}
