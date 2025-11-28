package com.amilcarsystems.binarygames.controller;

import com.amilcarsystems.binarygames.entity.LevelSearch;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LevelController {

    @FXML
    private TextField txtLevels;

    @FXML
    private TextField txtTarget;

    @FXML
    private Label lblResult;

    @FXML
    private void onSearch() {
        try {
            // Convertir lista de niveles desbloqueados
            String[] parts = txtLevels.getText().split(",");
            int[] levels = new int[parts.length];

            for (int i = 0; i < parts.length; i++) {
                levels[i] = Integer.parseInt(parts[i].trim());
            }

            // Nivel a buscar
            int target = Integer.parseInt(txtTarget.getText().trim());

            int index = LevelSearch.binarySearch(levels, target);

            if (index >= 0) {
                lblResult.setText("✔ Nivel " + target + " encontrado (posición " + index + ")");
            } else {
                lblResult.setText("✖ El nivel " + target + " no está desbloqueado.");
            }

        } catch (Exception e) {
            lblResult.setText("⚠ Ingresa valores válidos.");
        }
    }
}
