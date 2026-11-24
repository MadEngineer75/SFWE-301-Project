package com.example.sfwe_301_project;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

import java.io.IOException;

import frontend.StudentApplicationForm;
import javafx.scene.control.SplitPane;

public class HelloController {
    @FXML
    private Button loginButton;

    @FXML
    private ToggleButton dashboardButton;

    @FXML
    private ToggleButton applicationButton;


    @FXML
    protected void onLoginButtonClick(ActionEvent event) throws IOException {
        System.out.println("Login button clicked");
        // 1. Load the new FXML file
        Parent root = FXMLLoader.load(getClass().getResource("view-scholarships.fxml"));

        // 2. Get the current Stage from the event source
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // 3. Set the new Scene on the Stage
        Scene scene = new Scene(root, 850, 650);
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();
    }

    @FXML
    private void onApplicationsButtonClick(ActionEvent event) {
        SplitPane content = (SplitPane) ((Node) event.getSource())
                .getScene().lookup("#studentContent");
        content.getItems().set(1, new StudentApplicationForm().buildView());
    }
}
