package com.gerardosystem.app.Controller;

import com.gerardosystem.app.entity.Animal;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private ListView<Animal> lvDatos;

    @FXML
    private TextField tfAnimal;

    @FXML
    private TextField tfAño;

    @FXML
    private TextField tfColor;

    @FXML
    void onAgregar(ActionEvent event) {
        String animal = tfAnimal.getText();
        int año = Integer.parseInt(tfAño.getText());
        String color = tfColor.getText();
        Animal a = new Animal();
        a.setNombre(animal);
        a.setAño(año);
        a.setColor(color);
        lvDatos.getItems().add(a);
        tfAnimal.clear();
        tfAño.clear();
        tfColor.clear();



    }

}
