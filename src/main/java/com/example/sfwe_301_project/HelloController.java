package com.example.sfwe_301_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {
    @FXML
    private Button loginButton;

    @FXML
    protected void onLoginButtonClick(ActionEvent event) throws IOException {
        System.out.println("Login button clicked");
        // 1. Load the new FXML file
        Parent root = FXMLLoader.load(getClass().getResource("view-scholarships.fxml"));

        // 2. Get the current Stage from the event source
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // 3. Set the new Scene on the Stage
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
