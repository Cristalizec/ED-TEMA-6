package com.amilcarsystems.ordenlist.controller;

import com.amilcarsystems.ordenlist.entity.TemperatureSearch;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TemperatureController {

    @FXML
    private TextField txtTemperatures;

    @FXML
    private TextField txtTarget;

    @FXML
    private Label lblResult;

    @FXML
    private void onSearch() {
        try {
            String[] parts = txtTemperatures.getText().split(",");
            int[] temps = new int[parts.length];

            for (int i = 0; i < parts.length; i++) {
                temps[i] = Integer.parseInt(parts[i].trim());
            }

            int target = Integer.parseInt(txtTarget.getText().trim());

            int index = TemperatureSearch.binarySearch(temps, target);

            if (index >= 0) {
                lblResult.setText("Temperatura encontrada en el día: " + (index + 1));
            } else {
                lblResult.setText("Temperatura no registrada en el mes.");
            }

        } catch (Exception e) {
            lblResult.setText("Error: revisa tus datos.");
        }
    }
}
