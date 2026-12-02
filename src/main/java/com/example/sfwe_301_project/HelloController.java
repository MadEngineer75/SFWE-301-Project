package com.example.sfwe_301_project;

import backend.Scholarship;
import frontend.ScholarshipListCell;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

import frontend.StudentApplicationForm;
import frontend.ReviewApplication;
import frontend.ReviewerDashboard;
import frontend.ApplicantStatusView;
import java.util.List;

public class HelloController {
    private List<ReviewApplication> applications = ReviewApplication.testApplications(); //the test apps
    @FXML
    private Button loginButton;

    @FXML
    private ToggleButton dashboardButton;

    @FXML
    private ToggleButton applicationButton;


    @FXML
    protected void onLoginButtonClick(ActionEvent event) throws IOException {
        System.out.println("Login button clicked");
        Scholarship scholarshihp1 = new Scholarship("Scholarship 1", "$1000", "Description 1", "Org 1", LocalDate.now(), LocalDate.now().plusDays(10));

        ObservableList<Scholarship> scholarships = FXCollections.observableArrayList();
        scholarships.add(scholarshihp1);

        ListView<Scholarship> listView = new ListView<Scholarship>(scholarships);

        listView.setCellFactory(param -> new ScholarshipListCell());

        // 1. Load the new FXML file
        Parent root = FXMLLoader.load(getClass().getResource("view-scholarships.fxml"));

        // 2. Get the current Stage from the event source
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // 3. Set the new Scene on the Stage
        Scene scene = new Scene(root, 850, 650);

        SplitPane studentContentPane = (SplitPane) scene.lookup("#studentContent");
        studentContentPane.getItems().set(1, listView);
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

    @FXML
    private void onApplicationStatusClick(ActionEvent event)    { //show student app status and any notifications
        SplitPane content = (SplitPane) ((Node) event.getSource()).
                getScene().lookup("#studentContent");
        ApplicantStatusView dashboard = new ApplicantStatusView();
        content.getItems().set(1, dashboard.showApplicantStatus(applications));
    }

    @FXML
    private void onReviewerClick(ActionEvent event) { //shows hte apps so the reviewers can view and score them
        SplitPane content = (SplitPane) ((Node) event.getSource()).
                getScene().lookup("#studentContent");
        ReviewerDashboard dashboard = new ReviewerDashboard();
        content.getItems().set(1, dashboard.showAppReviews(applications, true));

    }

    @FXML
    private void onAdministratorCLick(ActionEvent event)    { //its the same as the reviewer but the admin does not have access to make review inputs so false
        SplitPane content = (SplitPane) ((Node) event.getSource()).
                getScene().lookup("#studentContent");
        ReviewerDashboard dashboard = new ReviewerDashboard();
        content.getItems().set(1, dashboard.showAppReviews(applications, false));
    }
}
