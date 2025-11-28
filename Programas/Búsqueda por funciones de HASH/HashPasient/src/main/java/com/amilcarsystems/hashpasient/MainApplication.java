package com.amilcarsystems.hashpasient;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("patient-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 620);
        stage.setTitle("Patient Hash Search System!");
        stage.setScene(scene);
        stage.show();
    }
}
