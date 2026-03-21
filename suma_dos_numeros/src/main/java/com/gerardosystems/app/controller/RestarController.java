package com.gerardosystems.app.controller;

import java.io.IOException;

import com.gerardosystems.app.App;

import javafx.util.Duration;
import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RestarController {

    @FXML
    private Label lblResultado;

    @FXML
    private TextField tfNumero1;
    @FXML
    private TextField tfNumero2;

    @FXML
    void onRestar(ActionEvent event) {
        int n1 = Integer.parseInt(tfNumero1.getText());
        int n2 = Integer.parseInt(tfNumero2.getText());
        int resultado = n1 - n2;
        lblResultado.setText("Resultado: " + resultado);
        {
            // Limpiar el resultado después de 3 segundos
            PauseTransition pause = new PauseTransition(Duration.seconds(3));
            pause.setOnFinished(e -> lblResultado.setText(""));
            pause.play();
        }
    }
     

   @FXML
    void onRegresar() throws IOException {
        App.setRoot("menu");
    
    }
}
