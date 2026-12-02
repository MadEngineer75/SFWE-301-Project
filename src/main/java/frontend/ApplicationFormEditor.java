package frontend;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import backend.ApplicationFormDefinition;

public class ApplicationFormEditor {

    // reusable alert window
    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Invalid Input");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public VBox buildView() {
        // create the entire editor with a vertical box
        VBox editor = new VBox(10);
        editor.setPadding(new Insets(24));

        // create title and style it
        Label title = new Label("Administrator Scholarship Application Form Creator");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // create form label and text field
        Label formName = new Label("Application form name");
        TextField formNameField = new TextField();

        // dropdown combo box with the scholarship type
        Label scholarshipTagLabel = new Label("Scholarship type");
        ComboBox<String> scholarshipTag = new ComboBox<>();
        scholarshipTag.getItems().addAll("Engineering Scholarship", "Financial Assistance Scholarship", "Academic Excellence Scholarship");

        // text box for the essay question field
        Label essayQuestionLabel = new Label("Essay Question");
        TextArea essayQuestion = new TextArea();
        essayQuestion.setPromptText("Enter the question the applicant must answer");
        essayQuestion.setWrapText(true);
        essayQuestion.setPrefRowCount(5);

        // required documents checklist
        Label documentsHeading = new Label("Required Supporting Documents");
        documentsHeading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        CheckBox transcriptRequired = new CheckBox("Academic transcript");
        CheckBox letterRecommendationRequired = new CheckBox("Letter of recommendation");
        CheckBox essayRequired = new CheckBox("Supplemental essay");

        // horizontal box for save/back buttons
        HBox editorButtonsBox = new HBox(8);

        // create save button, style it, instantiate event handler
        Button saveButton = new Button("Save Application Form");
        saveButton.setStyle("-fx-background-color: #0C234B; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;");
        saveButton.setOnAction(e -> {

            // getters that retrieve inputted info that needs to be saved to an application
            // and corresponding input validation and subsequent warning if a field is left blank
            String name = formNameField.getText();
            if(name.trim().isEmpty()) {
                showWarning("Scholarship name is required");
                return;
            }

            String scholarshipName = scholarshipTag.getValue();
            if(scholarshipName == null) {
                showWarning("Scholarship type is required");
                return;
            }

            String essayPrompt = essayQuestion.getText();
            if(essayPrompt.trim().isEmpty()) {
                showWarning("Essay prompt is required");
                return;
            }

            boolean essayIsRequired = essayRequired.isSelected();
            boolean transcriptIsRequired = transcriptRequired.isSelected();
            boolean letterIsRequired = letterRecommendationRequired.isSelected();

            // warning message if all three fields are left blank
            if(!essayIsRequired && !transcriptIsRequired && !letterIsRequired) {
                showWarning("Select at least one required document");
                return;
            }
        });

        // create back button, style it, instantiate event handler
        Button backButton = new Button("Back to Dashboard");
        backButton.setStyle("-fx-background-color: #444444; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;");
        backButton.setOnAction(e -> {

            Scene currentScene = editor.getScene(); // retrieve scene currently displaying the editor
            AdminDashboard newDash = new AdminDashboard(); //instantiate dashboard
            VBox newPage = newDash.buildView(); // construct n retrieve the dashboard's graphical interface
            currentScene.setRoot(newPage); // populates the newly constructed dash to where the editor used to be

        });

        // add buttons to the horizontal box
        editorButtonsBox.getChildren().addAll(saveButton, backButton);

        // add horiz. box to the editor
        editor.getChildren().addAll(title, formName, formNameField, scholarshipTagLabel, scholarshipTag, essayQuestionLabel, essayQuestion, documentsHeading, essayRequired, transcriptRequired, letterRecommendationRequired, editorButtonsBox);

        return editor;
    }
}
