package com.amilcarsystems.hashmap.controller;

import com.amilcarsystems.hashmap.entity.StudentHashTable;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class HashController {

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtSearch;

    @FXML
    private ListView<String> listView;

    @FXML
    private Label lblResult;

    private StudentHashTable hashTable = new StudentHashTable();

    @FXML
    private void addStudent() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            lblResult.setText("⚠ Ingresa matrícula y nombre.");
            return;
        }

        hashTable.addStudent(id, name);
        listView.getItems().add(id + " - " + name);
        lblResult.setText("Alumno agregado correctamente.");

        txtId.clear();
        txtName.clear();
    }

    @FXML
    private void searchStudent() {
        String id = txtSearch.getText().trim();

        if (id.isEmpty()) {
            lblResult.setText("⚠ Ingresa una matrícula a buscar.");
            return;
        }

        String found = hashTable.searchStudent(id);

        if (found != null) {
            lblResult.setText("✔ Encontrado: " + found);
        } else {
            lblResult.setText("✖ No existe un alumno con esa matrícula.");
        }
    }
}
