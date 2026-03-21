package com.gerardosystems.app.controller;

import java.io.IOException;

import com.gerardosystems.app.App;

import javafx.fxml.FXML;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}