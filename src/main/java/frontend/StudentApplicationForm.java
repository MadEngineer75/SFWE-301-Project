package frontend;

import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import java.util.ArrayList;
import backend.Student;
import backend.ScholarshipApplicationForm;
import java.io.File;
import java.util.List;
import javafx.stage.FileChooser;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Priority;


public class StudentApplicationForm {
    private static final ArrayList<ScholarshipApplicationForm> submissions = new ArrayList<>();

    private static List<ScholarshipApplicationForm> getSubmissions() {
        return new ArrayList<>(submissions);
    }

    public VBox buildView() {
        VBox form = new VBox(10);

        Label nameLabel = new Label("Full name:");
        TextField nameField = new TextField();
        form.getChildren().addAll(nameLabel, nameField);

        Label StudentIDLabel = new Label("Student ID:");
        TextField StudentIDField = new TextField();
        form.getChildren().addAll(StudentIDLabel, StudentIDField);

        Label NetID = new Label("Net ID:");
        TextField NetIDField = new TextField();
        form.getChildren().addAll(NetID, NetIDField);

        Label MajorLabel = new Label("Major:");
        ComboBox<String> MajorCombo = new ComboBox<>();
        MajorCombo.getItems().addAll("Software Engineering", "Electrical Engineering");
        form.getChildren().addAll(MajorLabel, MajorCombo);

        Label MinorLabel = new Label("Minor (optional):");
        ComboBox<String> MinorCombo = new ComboBox<>();
        MinorCombo.getItems().addAll("Mathematics", "Business Administration");
        form.getChildren().addAll(MinorLabel, MinorCombo);

        Label AcademicLabel = new Label("Academic achievements:");
        TextArea achievementsField = new TextArea();
        achievementsField.setPrefRowCount(3);
        form.getChildren().addAll(AcademicLabel, achievementsField);

        Label StudentIncomeLabel = new Label("Student Income:");
        TextField incomeField = new TextField();
        incomeField.setPromptText("Whole dollars, e.g. 12000");
        form.getChildren().addAll(StudentIncomeLabel, incomeField);

        Label EssayResponseLabel = new Label("Essay Response:");
        TextArea essayResponseField = new TextArea();
        essayResponseField.setPrefRowCount(5);
        essayResponseField.setWrapText(true);
        form.getChildren().addAll(EssayResponseLabel, essayResponseField);

        ArrayList<File> attachedFiles = new ArrayList<>();
        VBox attachmentList = new VBox(4);

        Button attachButton = new Button("Attach documents");
        form.getChildren().addAll(attachButton, attachmentList);

        attachButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select supporting documents");

            List<File> selectedFiles = fileChooser.showOpenMultipleDialog(form.getScene().getWindow());

            if (selectedFiles != null) {
                for (File file : selectedFiles) {
                    attachedFiles.add(file);
                    attachmentList.getChildren().add(new Label(file.getName()));
                }
            }
        });

        Button submitButton = new Button("Submit application");
        Label messageLabel = new Label();
        form.getChildren().addAll(messageLabel, submitButton);

        submitButton.setOnAction(e -> {
            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                messageLabel.setText("Please enter full name");
                return;
            }

            String studentID = StudentIDField.getText().trim();
            int studentId;
            try {
                studentId = Integer.parseInt(studentID);
            } catch (NumberFormatException ex) {
                messageLabel.setText("Please enter student ID");
                return;
            }

            String netID = NetIDField.getText().trim();
            if (netID.isEmpty()) {
                messageLabel.setText("Please enter net ID");
                return;
            }

            String major = MajorCombo.getValue();
            if (major == null) {
                messageLabel.setText("Please select your major");
                return;
            }

            String minor = MinorCombo.getValue();

            String incomeText = incomeField.getText().trim();
            Integer income = null;
            if (!incomeText.isEmpty()) {
                try {
                    income = Integer.parseInt(incomeText);
                }
                catch (NumberFormatException ex) {
                    messageLabel.setText("Please enter income in whole dollars");
                    return;
                }
            }

            String essay = essayResponseField.getText().trim();
            if (essay.isEmpty()) {
                messageLabel.setText("Please enter essay response");
                return;
            }

            ArrayList<String> achievements = new ArrayList<>();
            String[] lines = achievementsField.getText().split("\\R");
            for (String line : lines) {
                String trimmedLine = line.trim();
                if (!trimmedLine.isEmpty()) {
                    achievements.add(trimmedLine);
                }
            }

            Student student = new Student(name, studentId, netID, major, minor);
            ScholarshipApplicationForm application = new ScholarshipApplicationForm(student);
            application.setGoalDescription(essay);
            application.setAchievements(achievements);
            application.setStudentIncome(income);

            application.setSupportingDocuments(attachedFiles);

            submissions.add(application);

            messageLabel.setText("Application submitted");
        });

        ScrollPane scrollPane = new ScrollPane(form);
        scrollPane.setFitToWidth(true);

        VBox view = new VBox(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        return view;
    }
}
