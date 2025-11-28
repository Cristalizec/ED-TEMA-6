package com.amilcarsystems.studentsearch.controller;

import com.amilcarsystems.studentsearch.entity.NameSearch;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class NameSearchController {

    @FXML
    private TextField txtNames;

    @FXML
    private TextField txtTarget;

    @FXML
    private Label lblResult;

    @FXML
    private void onSearch() {
        try {
            // Convertimos los nombres ingresados separados por comas
            String[] names = txtNames.getText().split(",");

            // Nombre que queremos buscar
            String target = txtTarget.getText().trim();

            int result = NameSearch.search(names, target);

            if (result >= 0) {
                lblResult.setText("Nombre encontrado en posición: " + result);
            } else {
                lblResult.setText("Nombre NO encontrado.");
            }

        } catch (Exception e) {
            lblResult.setText("Ocurrió un error. Revisa los datos.");
        }
    }
}

