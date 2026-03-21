package com.gerardosystem.app.controller;

import com.gerardosystem.app.entity.Persona;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;


public class MainController {
    private Persona persona;

    @FXML
    private ListView<Persona> lvDatos;

    @FXML
    private TextField tfEdad;

    @FXML
    private TextField tfNombre;

    @FXML
    void onAgregar(ActionEvent event) {
        String nombre=tfNombre.getText();
        int edad = Integer.parseInt(tfEdad.getText());
        Persona persona = new Persona(nombre, edad);
        lvDatos.getItems().add(persona);
        tfNombre.clear();
        tfEdad.clear();

    }

}
