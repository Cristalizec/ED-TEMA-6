package com.amilcarsystems.binarygames;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("level-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 420);
        stage.setTitle("Binary Search - Game Levels!");
        stage.setScene(scene);
        stage.show();
    }
}
