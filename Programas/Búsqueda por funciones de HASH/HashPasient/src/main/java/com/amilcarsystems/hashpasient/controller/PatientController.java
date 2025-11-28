package com.amilcarsystems.hashpasient.controller;

import com.amilcarsystems.hashpasient.entity.Patient;
import com.amilcarsystems.hashpasient.entity.PatientTable;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PatientController {

    @FXML private TextField txtExp;
    @FXML private TextField txtName;
    @FXML private TextField txtAge;

    @FXML private TextField txtSearch;

    @FXML private Label lblResult;

    @FXML private ListView<String> listView;

    private PatientTable table = new PatientTable();

    @FXML
    private void addPatient() {
        try {
            String exp = txtExp.getText().trim();
            String name = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());

            if (exp.isEmpty() || name.isEmpty()) {
                lblResult.setText("⚠ Todos los campos son obligatorios.");
                return;
            }

            Patient p = new Patient(exp, name, age);
            table.addPatient(p);

            listView.getItems().add(p.toString());
            lblResult.setText("✔ Paciente registrado.");

            txtExp.clear();
            txtName.clear();
            txtAge.clear();

        } catch (Exception e) {
            lblResult.setText("⚠ Edad inválida.");
        }
    }

    @FXML
    private void searchPatient() {
        String exp = txtSearch.getText().trim();

        Patient found = table.search(exp);

        if (found != null) {
            lblResult.setText("✔ Encontrado: " + found.toString());
        } else {
            lblResult.setText("✖ No existe un paciente con ese expediente.");
        }
    }
}
