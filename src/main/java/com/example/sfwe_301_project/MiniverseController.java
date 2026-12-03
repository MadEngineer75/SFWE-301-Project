package com.example.sfwe_301_project;

import backend.Scholarship;
import frontend.ScholarshipListCell;
import frontend.AdminDashboard;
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
import javafx.scene.layout.VBox;

public class MiniverseController {

    private boolean isApplicationOpen(Scholarship scholarship) {
        return "Open".equals(scholarship.isScholarshipOpoen());
    }

    private List<ReviewApplication> applications = ReviewApplication.testApplications(); //the test apps
    @FXML
    private Button loginButton;

    @FXML
    private ToggleButton dashboardButton;

    @FXML
    private ToggleButton applicationsButton;

    @FXML
    private ToggleButton scholarshipsButton;

    private final ObservableList<Scholarship> scholarships = FXCollections.observableArrayList();
    private final ListView<Scholarship> listView = new ListView<Scholarship>(scholarships);

    {
        Scholarship scholarship1 = new Scholarship(
                "Engineering Student Success Award", "$1,500",
                "Supports engineering students who use their coursework or projects "
                        + "to solve a problem in their community.",
                "Engineering Alumni Fund",
                LocalDate.now().minusDays(7), LocalDate.now().plusDays(14));

        Scholarship scholarship2 = new Scholarship(
                "First-Generation Engineering Award", "$1,000",
                "Supports first-generation students pursuing an engineering degree.",
                "First-Generation Student Fund",
                LocalDate.now().minusDays(30), LocalDate.now().minusDays(5));
        Scholarship scholarship3 = new Scholarship("Scholarship 3", "$3000", "Description 3", "Org 1", LocalDate.now().minusDays(90), LocalDate.now().plusDays(42));
        Scholarship scholarship4 = new Scholarship("Scholarship 4", "$4000", "Description 4", "Org 3", LocalDate.now().minusDays(69), LocalDate.now().plusDays(88));
        Scholarship scholarship5 = new Scholarship("Scholarship 5", "$2500", "Description 5", "Org 2", LocalDate.now().minusDays(-6), LocalDate.now().plusDays(55));
        Scholarship scholarship6 = new Scholarship("Scholarship 6", "$9001", "Description 6", "Org 4", LocalDate.now().minusDays(46), LocalDate.now().plusDays(320));
        Scholarship scholarship7 = new Scholarship("Scholarship 7", "$7000", "Description 7", "Org 5", LocalDate.now().minusDays(5), LocalDate.now().plusDays(36));
        Scholarship scholarship8 = new Scholarship("Scholarship 8", "$8000", "Description 8", "Org 6", LocalDate.now().minusDays(27), LocalDate.now().plusDays(-1));

        scholarships.add(scholarship1);
        scholarships.add(scholarship2);
        scholarships.add(scholarship3);
        scholarships.add(scholarship4);
        scholarships.add(scholarship5);
        scholarships.add(scholarship6);
        scholarships.add(scholarship7);
        scholarships.add(scholarship8);
        listView.setCellFactory(param -> new ScholarshipListCell());

        listView.setOnMouseClicked(event -> {
            Scholarship selected = listView.getSelectionModel().getSelectedItem();

            if (event.getClickCount() != 2 || selected == null) {
                return;
            }

            SplitPane content = (SplitPane) listView.getScene().lookup("#studentContent");

            Label title = new Label(selected.getScholarshipName());
            title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

            Label award = new Label("Award: " + selected.getScholarshipAward());
            Label deadline = new Label("Deadline: " + selected.getApplicationEndDate());

            Button applyButton = new Button("Apply");
            applyButton.setDisable(!isApplicationOpen(selected));
            applyButton.setOnAction(e -> {
                content.getItems().set(1,
                        new StudentApplicationForm().buildView(applications, selected));
                applicationsButton.setSelected(true);
            });

            Button backButton = new Button("Back to Scholarships");
            backButton.setOnAction(e -> {
                content.getItems().set(1, listView);
                scholarshipsButton.setSelected(true);
            });

            Label sponsor = new Label("Sponsor: " + selected.getOrganizationName());
            Label description = new Label(selected.getScholarshipDescription());
            description.setWrapText(true);

            VBox details = new VBox(12, title, sponsor, award, deadline,
                    description, applyButton, backButton);
            details.setStyle("-fx-padding: 20;");
            content.getItems().set(1, details);
        });
    }

    @FXML
    protected void onLoginButtonClick(ActionEvent event) throws IOException {

        // 1. Load the new FXML file
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view-scholarships.fxml"));
        Parent root = loader.load();
        MiniverseController scholarshipController = loader.getController();

        // 2. Get the current Stage from the event source
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // 3. Set the new Scene on the Stage
        Scene scene = new Scene(root, 850, 650);

        SplitPane studentContentPane = (SplitPane) scene.lookup("#studentContent");
        studentContentPane.getItems().set(1, scholarshipController.listView);
        stage.setScene(scene);
        stage.sizeToScene();
        stage.show();
    }

    @FXML
    private void onScholarshipsButtonClick(ActionEvent event) {

        SplitPane content = (SplitPane) ((Node) event.getSource()).getScene().lookup("#studentContent");
        content.getItems().set(1, listView);
    }

    @FXML
    private void onApplicationsButtonClick(ActionEvent event) {
        SplitPane content = (SplitPane) ((Node) event.getSource())
                .getScene().lookup("#studentContent");
        Scholarship selected = listView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            new Alert(Alert.AlertType.INFORMATION, "Select a scholarship first.")
                    .showAndWait();
            return;
        }

        if (!isApplicationOpen(selected)) {
            new Alert(Alert.AlertType.INFORMATION,
                    "This scholarship is not accepting applications right now.")
                    .showAndWait();
            return;
        }

        content.getItems().set(1,
                new StudentApplicationForm().buildView(applications, selected));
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
        content.getItems().set(1, new AdminDashboard(applications).buildView());
    }
}
