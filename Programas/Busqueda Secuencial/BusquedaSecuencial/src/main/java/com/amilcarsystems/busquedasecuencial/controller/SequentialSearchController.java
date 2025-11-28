package com.amilcarsystems.busquedasecuencial.controller;

import com.amilcarsystems.busquedasecuencial.entity.SequentialSearchModel;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Arrays;

public class SequentialSearchController {

    @FXML
    private TextArea txtArray;

    @FXML
    private TextField txtNumber;

    @FXML
    private Label lblResult;

    private SequentialSearchModel model;

    @FXML
    public void initialize() {
        model = new SequentialSearchModel(15);
        showArray();
    }

    private void showArray() {
        txtArray.setText(Arrays.toString(model.getArray()));
    }

    @FXML
    public void search() {
        try {
            int value = Integer.parseInt(txtNumber.getText());
            String result = model.sequentialSearch(value);
            lblResult.setText(result);
        } catch (Exception e) {
            lblResult.setText("Enter a valid number");
        }
    }

    @FXML
    public void newArray() {
        model.regenerateArray();
        showArray();
        lblResult.setText("New array generated");
    }
}

