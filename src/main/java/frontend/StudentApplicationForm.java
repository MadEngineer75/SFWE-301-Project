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
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import backend.Scholarship;
import backend.ApplicationFormDefinition;
import backend.ApplicationFormRepository;
import java.util.LinkedHashMap;
import java.util.Map;

public class StudentApplicationForm {
    private static final ArrayList<ScholarshipApplicationForm> submissions = new ArrayList<>();

    private static List<ScholarshipApplicationForm> getSubmissions() {
        return new ArrayList<>(submissions);
    }

    public VBox buildView(List<ReviewApplication> applications, Scholarship scholarship) {
        VBox form = new VBox(10);

        form.setPadding(new Insets(24));

        Label title = new Label("Apply for " + scholarship.getScholarshipName());
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        form.getChildren().add(title);

        Label nameLabel = new Label("Full name:");
        TextField nameField = new TextField();
        form.getChildren().addAll(nameLabel, nameField);

        Label StudentIDLabel = new Label("Student ID:");
        TextField StudentIDField = new TextField();

        Label NetID = new Label("Net ID:");
        TextField NetIDField = new TextField();


        VBox studentIdGroup = new VBox(4, StudentIDLabel, StudentIDField);
        VBox netIdGroup = new VBox(4, NetID, NetIDField);

        HBox idRow = new HBox(16, studentIdGroup, netIdGroup);
        HBox.setHgrow(studentIdGroup, Priority.ALWAYS);
        HBox.setHgrow(netIdGroup, Priority.ALWAYS);

        form.getChildren().add(idRow);

        Label MajorLabel = new Label("Major:");
        ComboBox<String> MajorCombo = new ComboBox<>();
        MajorCombo.getItems().addAll("Software Engineering", "Electrical Engineering");


        Label MinorLabel = new Label("Minor (optional):");
        ComboBox<String> MinorCombo = new ComboBox<>();
        MinorCombo.getItems().addAll("Mathematics", "Business Administration");

        MajorCombo.setMaxWidth(Double.MAX_VALUE);
        MinorCombo.setMaxWidth(Double.MAX_VALUE);

        VBox majorGroup = new VBox(4, MajorLabel, MajorCombo);
        VBox minorGroup = new VBox(4, MinorLabel, MinorCombo);

        HBox degreeRow = new HBox(16, majorGroup, minorGroup);
        HBox.setHgrow(majorGroup, Priority.ALWAYS);
        HBox.setHgrow(minorGroup, Priority.ALWAYS);

        Label academicHeading = new Label("Academic Information");
        academicHeading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        form.getChildren().addAll(academicHeading, degreeRow);

        Label AcademicLabel = new Label("Academic achievements:");
        TextArea achievementsField = new TextArea();
        achievementsField.setPrefRowCount(3);
        form.getChildren().addAll(AcademicLabel, achievementsField);
        achievementsField.setPromptText("Enter one achievement per line");


        Label StudentIncomeLabel = new Label("Student Income:");
        TextField incomeField = new TextField();
        incomeField.setPromptText("Whole dollars, e.g. 12000");
        Label detailsHeading = new Label("Application Details");
        detailsHeading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        form.getChildren().add(detailsHeading);

        incomeField.setMaxWidth(220);
        form.getChildren().addAll(StudentIncomeLabel, incomeField);

        List<String> requiredDocuments = new ArrayList<>();
        String essayPrompt = "Essay Response:";

        for (ApplicationFormDefinition template : ApplicationFormRepository.getSavedForms()) {
            if (scholarship.getScholarshipName().equals(template.getScholarshipName())) {
                essayPrompt = template.getEssayQuestion();
                requiredDocuments = template.getRequiredDocuments();
            }
        }

        Label EssayResponseLabel = new Label(essayPrompt);
        EssayResponseLabel.setWrapText(true);
        TextArea essayResponseField = new TextArea();
        essayResponseField.setPrefRowCount(5);
        essayResponseField.setWrapText(true);
        form.getChildren().addAll(EssayResponseLabel, essayResponseField);

        essayResponseField.setWrapText(true);

        ArrayList<File> attachedFiles = new ArrayList<>();
        VBox attachmentList = new VBox(4);

        Button attachButton = new Button("Attach documents");
        Label documentsHeading = new Label("Supporting Documents");
        documentsHeading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        form.getChildren().add(documentsHeading);
        Map<String, File> requiredUploads = new LinkedHashMap<>();

        if (!requiredDocuments.isEmpty()) {
            form.getChildren().add(new Label("Required documents:"));

            for (String documentType : requiredDocuments) {
                requiredUploads.put(documentType, null);

                Button uploadButton = new Button("Attach " + documentType);
                Label filename = new Label("No file selected");

                uploadButton.setOnAction(event -> {
                    FileChooser chooser = new FileChooser();
                    chooser.setTitle("Select " + documentType);
                    File file = chooser.showOpenDialog(uploadButton.getScene().getWindow());

                    if (file != null) {
                        requiredUploads.put(documentType, file);
                        filename.setText(file.getName());
                    }
                });

                form.getChildren().addAll(uploadButton, filename);
            }
        }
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
        submitButton.setText("Submit Application");
        submitButton.setStyle(
                "-fx-background-color: #0C234B; -fx-text-fill: white; " +
                        "-fx-font-weight: bold; -fx-padding: 10 18; -fx-background-radius: 6;"
        );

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

            ArrayList<File> submittedFiles = new ArrayList<>(attachedFiles);

            for (Map.Entry<String, File> upload : requiredUploads.entrySet()) {
                if (upload.getValue() == null || !upload.getValue().isFile()) {
                    messageLabel.setText("Please attach: " + upload.getKey());
                    return;
                }

                submittedFiles.add(upload.getValue());
            }

            Student student = new Student(name, studentId, netID, major, minor);
            ScholarshipApplicationForm application = new ScholarshipApplicationForm(student);
            application.setGoalDescription(essay);
            application.setAchievements(achievements);
            application.setStudentIncome(income);

            application.setSupportingDocuments(submittedFiles);

            submissions.add(application);

            ReviewApplication reviewEntry = new ReviewApplication(
                    name,
                    String.valueOf(studentId),
                    major,
                    scholarship.getScholarshipName(),
                    essay,
                    "Submitted",
                    scholarship.getApplicationEndDate().toString(),
                    null
            );

            reviewEntry.setSupportingDocuments(submittedFiles);
            applications.add(reviewEntry);

            messageLabel.setText("Application submitted");
        });

        ScrollPane scrollPane = new ScrollPane(form);
        scrollPane.setFitToWidth(true);

        VBox view = new VBox(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        return view;
    }
}
