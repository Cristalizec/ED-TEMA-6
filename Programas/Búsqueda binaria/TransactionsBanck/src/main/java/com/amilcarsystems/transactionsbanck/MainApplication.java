package com.amilcarsystems.transactionsbanck;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("transaction-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 520, 420);
        stage.setTitle("Binary Search - Bank Transactions!");
        stage.setScene(scene);
        stage.show();
    }
}
