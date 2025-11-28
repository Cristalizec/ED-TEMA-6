package com.amilcarsystems.hashsecurity.controller;

import com.amilcarsystems.hashsecurity.entity.PasswordHash;
import com.amilcarsystems.hashsecurity.entity.UserDatabase;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class PasswordController {

    @FXML private TextField txtUsernameReg;
    @FXML private PasswordField txtPasswordReg;

    @FXML private TextField txtUsernameLog;
    @FXML private PasswordField txtPasswordLog;

    @FXML private Label lblResult;

    @FXML private ListView<String> listView;

    private UserDatabase db = new UserDatabase();

    @FXML
    private void registerUser() {
        String user = txtUsernameReg.getText().trim();
        String pass = txtPasswordReg.getText().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            lblResult.setText("⚠ Todos los campos son obligatorios.");
            return;
        }

        String hash = PasswordHash.hash(pass);
        db.register(user, hash);

        listView.getItems().add(user + " | Hash: " + hash.substring(0, 20) + "...");
        lblResult.setText("✔ Usuario registrado con hash.");

        txtUsernameReg.clear();
        txtPasswordReg.clear();
    }

    @FXML
    private void loginUser() {
        String user = txtUsernameLog.getText().trim();
        String pass = txtPasswordLog.getText().trim();

        boolean ok = db.login(user, pass);

        if (ok) {
            lblResult.setText("✔ Acceso permitido.");
        } else {
            lblResult.setText("✖ Usuario o contraseña incorrectos.");
        }
    }
}
