package com.example.sfwe_301_project;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;

public class MiniverseApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        double width = screenBounds.getWidth() * 0.25;  // 80% of screen width
        double height = screenBounds.getHeight() * 0.25; // 70% of screen height

        FXMLLoader fxmlLoader = new FXMLLoader(MiniverseApplication.class.getResource("start-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("University of Arizona Scholarship Miniverse");

        stage.setScene(scene);
        stage.show();
    }
}
