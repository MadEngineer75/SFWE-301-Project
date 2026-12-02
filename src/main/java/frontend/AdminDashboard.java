package frontend;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.geometry.Insets;
import javafx.scene.Scene;

public class AdminDashboard {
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
            ApplicationFormEditor newEditor = new ApplicationFormEditor(); //instantiate application form editor
            VBox newPage = newEditor.buildView(); // construct n retrieve the editor's graphical interface
            currentScene.setRoot(newPage); // populates the newly constructed editor page to where the dashboard used to be

        });

        // create application edit button, style it, instantiate event handler
        Button editApplForm = new Button("Edit Application Form");
        editApplForm.setStyle("-fx-background-color: #444444; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;");
        editApplForm.setOnAction(e -> {
            // TODO: Retrieve and display existing application forms
        });

        // add buttons to a horizontal box
        formsBox.getChildren().addAll(createApplForm, editApplForm);

        // all horizontal box and titles to the vertical box
        dashboard.getChildren().addAll(title, subtitle, formsBox);

        return dashboard;

    }
}
