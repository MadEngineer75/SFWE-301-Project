package frontend;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.*;
import backend.ApplicationFormDefinition;
import backend.ApplicationFormRepository;


public class ApplicationFormEditor {

    // reusable alert window for input fields
    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Invalid Input");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    // alert for success saves
    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private ApplicationFormDefinition existingForm;
    private List<ReviewApplication> applications;

    // constructor for when the create button is selected and the form is empty
    public ApplicationFormEditor(List<ReviewApplication> applications) {
        this.existingForm = null;
        this.applications = applications;
    }
    // constructor for when the edit button is selected and form is not empty
    public ApplicationFormEditor(ApplicationFormDefinition existingForm, List<ReviewApplication> applications) {
        this.existingForm = existingForm;
        this.applications = applications;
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
        scholarshipTag.getItems().addAll(
                "Scholarship 1", "Scholarship 2", "Scholarship 3", "Scholarship 4",
                "Scholarship 5", "Scholarship 6", "Scholarship 7", "Scholarship 8");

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

        // if fields are filled in, we want to set the fields with the getters from ApplicationFormDefinition class
        if(existingForm != null) {
            formNameField.setText(existingForm.getFormName());
            scholarshipTag.setValue(existingForm.getScholarshipName());
            essayQuestion.setText(existingForm.getEssayQuestion());
            ArrayList<String> documents = existingForm.getRequiredDocuments();

            essayRequired.setSelected(documents.contains("Supplemental Essay"));
            transcriptRequired.setSelected(documents.contains("Student's current academic transcript"));
            letterRecommendationRequired.setSelected(documents.contains("Letter of recommendation"));
        }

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
            // list that stores selected required documents
            ArrayList<String> requiredDocuments = new ArrayList<>();

            if(essayIsRequired) {
                requiredDocuments.add("Supplemental Essay");
            }
            if(transcriptIsRequired) {
                requiredDocuments.add("Student's current academic transcript");
            }
            if(letterIsRequired) {
                requiredDocuments.add("Letter of recommendation");
            }

            // to save, check if it exists, if so, create object, if not, set the fields using ApplicationFormDefinition setters and save to the repository class
            if(existingForm == null) {
                // create and save new form
                ApplicationFormDefinition newForm = new ApplicationFormDefinition(name, scholarshipName, essayPrompt, requiredDocuments);
                ApplicationFormRepository.saveForm(newForm);

                // pop-up window in accordance with LLR-16
                showSuccess("Application form successfully created.");
            }
            else {
                existingForm.setFormName(name);
                existingForm.setScholarshipName(scholarshipName);
                existingForm.setEssayQuestion(essayPrompt);
                existingForm.setRequiredDocuments(requiredDocuments);

                ApplicationFormRepository.saveToFile();

                // pop-up window in accordance with LLR-16
                showSuccess("Application form successfully updated.");
            }
        });

        // create back button, style it, instantiate event handler
        Button backButton = new Button("Back to Dashboard");
        backButton.setStyle("-fx-background-color: #444444; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;");
        backButton.setOnAction(e -> {

            Scene currentScene = editor.getScene(); // retrieve scene currently displaying the editor
            AdminDashboard newDash = new AdminDashboard(applications); //instantiate dashboard
            VBox newPage = newDash.buildView(); // construct n retrieve the dashboard's graphical interface
            SplitPane content = (SplitPane) currentScene.lookup("#studentContent");
            content.getItems().set(1, newPage);// populates the newly constructed dash to where the editor used to be

        });

        // add buttons to the horizontal box
        editorButtonsBox.getChildren().addAll(saveButton, backButton);

        // add horiz. box to the editor
        editor.getChildren().addAll(title, formName, formNameField, scholarshipTagLabel, scholarshipTag, essayQuestionLabel, essayQuestion, documentsHeading, essayRequired, transcriptRequired, letterRecommendationRequired, editorButtonsBox);

        return editor;
    }
}
