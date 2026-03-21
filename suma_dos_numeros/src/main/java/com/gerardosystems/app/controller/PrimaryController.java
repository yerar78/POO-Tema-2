package com.gerardosystems.app.controller;

import java.io.IOException;

import com.gerardosystems.app.App;

import javafx.fxml.FXML;

public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
