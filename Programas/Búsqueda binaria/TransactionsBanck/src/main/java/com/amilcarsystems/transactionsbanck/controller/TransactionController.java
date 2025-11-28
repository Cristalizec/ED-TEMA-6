package com.amilcarsystems.transactionsbanck.controller;

import com.amilcarsystems.transactionsbanck.entity.TransactionSearch;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TransactionController {

    @FXML
    private TextField txtAmounts;

    @FXML
    private TextField txtTarget;

    @FXML
    private Label lblResult;

    @FXML
    private void onSearch() {
        try {
            // Convertir lista de montos
            String[] parts = txtAmounts.getText().split(",");
            double[] amounts = new double[parts.length];

            for (int i = 0; i < parts.length; i++) {
                amounts[i] = Double.parseDouble(parts[i].trim());
            }

            double target = Double.parseDouble(txtTarget.getText().trim());

            int pos = TransactionSearch.binarySearch(amounts, target);

            if (pos >= 0) {
                lblResult.setText("✔ Transacción encontrada en índice: " + pos);
            } else {
                lblResult.setText("✖ La transacción no existe en el historial.");
            }

        } catch (Exception e) {
            lblResult.setText("⚠ Error: datos inválidos.");
        }
    }
}
