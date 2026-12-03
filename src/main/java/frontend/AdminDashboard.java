package frontend;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import backend.ApplicationFormDefinition;
import backend.ApplicationFormRepository;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Alert;
import java.util.ArrayList;
import java.util.Optional;
import javafx.scene.control.SplitPane;
import java.util.List;

public class AdminDashboard {
    private List<ReviewApplication> applications;

    public AdminDashboard(List<ReviewApplication> applications) {
        this.applications = applications;
    }

    public VBox buildView() {

        // create the entire dashboard with a vertical box
        VBox dashboard = new VBox(10);
        dashboard.setPadding(new Insets(24));

        // add title and style the text
        Label title = new Label("Administrator Scholarship Dashboard");
        Label subtitle = new Label("Add a new form or make edits to existing application");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        subtitle.setStyle("-fx-font-size: 14px;");

        // create a horiz. box and add buttons to it
        HBox formsBox = new HBox(8);

        // create application creation button, style it, instantiate event handler
        Button createApplForm = new Button("Create Application Form");
        createApplForm.setStyle("-fx-background-color: #0C234B; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;");
        createApplForm.setOnAction(e -> {

            Scene currentScene = dashboard.getScene(); // retrieve scene currently displaying the dashboard
            ApplicationFormEditor newEditor = new ApplicationFormEditor(applications); //instantiate application form editor
            VBox newPage = newEditor.buildView(); // construct n retrieve the editor's graphical interface
            SplitPane content = (SplitPane) currentScene.lookup("#studentContent");
            content.getItems().set(1, newPage); // populates the newly constructed editor page to where the dashboard used to be
        });

        // create application edit button, style it, instantiate event handler
        Button editApplForm = new Button("Edit Application Form");
        editApplForm.setStyle("-fx-background-color: #444444; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;");
        editApplForm.setOnAction(e -> {

            ArrayList<ApplicationFormDefinition> savedForms = ApplicationFormRepository.getSavedForms();
            // if empty,output a message
            if(savedForms.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("There are no saved applications");
                alert.showAndWait();
                return;
            }
            // otherwise, we display the forms admin can choose from to edit
            ChoiceDialog<ApplicationFormDefinition> dialog = new ChoiceDialog<>(savedForms.get(0), savedForms);
            dialog.setTitle("Edit application");
            dialog.setHeaderText("Applications to choose from");
            dialog.setContentText("Application form:");

            Optional<ApplicationFormDefinition> selectedApplication = dialog.showAndWait();
            // alternatively, the administrator can cancel
            if(!selectedApplication.isPresent()) {
                return;
            }
            // but if they don't cancel
            Scene currentScene = dashboard.getScene(); // retrieve scene currently displaying the dashboard
            ApplicationFormEditor editEditor = new ApplicationFormEditor(selectedApplication.get(), applications); //instantiate application form editor
            VBox newPage = editEditor.buildView(); // construct n retrieve the editor's graphical interface
            SplitPane content = (SplitPane) currentScene.lookup("#studentContent");
            content.getItems().set(1, newPage);  // populates the newly constructed editor page to where the dashboard used to be
        });
            Button viewReviews = new Button("View Application Reviews");
            viewReviews.setStyle("-fx-background-color: #444433; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;");

        viewReviews.setOnAction(e -> {
                Scene currentScene = dashboard.getScene();
                SplitPane content = (SplitPane) currentScene.lookup("#studentContent");
                ReviewerDashboard reviewer = new ReviewerDashboard();
                content.getItems().set(1, reviewer.showAppReviews(applications, false));

        });

        // add buttons to a horizontal box
        formsBox.getChildren().addAll(createApplForm, editApplForm, viewReviews);

        // all horizontal box and titles to the vertical box
        dashboard.getChildren().addAll(title, subtitle, formsBox);

        return dashboard;

    }
}
