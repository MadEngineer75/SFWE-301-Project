package frontend;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.List;
import java.io.File;
import java.awt.Desktop;
import java.io.IOException;


public class ReviewerDashboard {

    public VBox showAppReviews(List <ReviewApplication> applications, boolean reviewerMode)    {
        Label title = new Label();

        if(reviewerMode)    { //will eitehr be in the reviewer or admin dashboard
            title.setText("Reviewer Dashboard");
        }
        else {
            title.setText("Administrator Dashboard");
        }
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;"); //The dashboard should bbe big and bolded

        //list the submitted apps

        ListView<ReviewApplication> applicationList  = new ListView<>();
        applicationList.setItems(FXCollections.observableArrayList(applications));
        applicationList.setPrefWidth(300);
        applicationList.setPrefHeight(450);

        //The dtaa for a selected app

        Label scholarshipLabel = new Label();
        Label studentLabel = new Label();
        Label statusLabel = new Label();
        Label scoreLabel = new Label();
        Label commentLabel = new Label();
        VBox documentsBox = new VBox(4);
        studentLabel.setWrapText(true);
        commentLabel.setWrapText(true);


        TextArea essayArea = new TextArea();
        essayArea.setEditable(false);
        essayArea.setWrapText(true);
        essayArea.setPrefRowCount(3);

        TextField scoreField = new TextField();
        scoreField.setPromptText("Enter score");

        TextArea commentField = new TextArea();
        commentField.setPromptText("Enter reviewer comments");
        commentField.setWrapText(true);
        commentField.setPrefRowCount(3);

        Label messageLabel = new Label();

        VBox details = new VBox(8,
                scholarshipLabel,
                studentLabel,
                statusLabel,
                new Label("Essay Response:"),
                essayArea,
                scoreLabel,
                commentLabel,
                new Label("Supporting Documents:"),
                documentsBox
        );
        details.setPrefWidth(600);

        //get the data for the current selected app
        applicationList.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, selected) ->  {
            //used listener instead of a button. This updates the infromation when a new app is chosen by the user
            documentsBox.getChildren().clear();

            if (selected == null) {
                return;
            }

            List<File> documents = selected.getSupportingDocuments();

            if (documents.isEmpty()) {
                documentsBox.getChildren().add(new Label("No attachments"));
            } else {
                for (File document : documents) {
                    Hyperlink link = new Hyperlink(document.getName());

                    link.setOnAction(event -> {
                        try {
                            Desktop.getDesktop().open(document);
                        } catch (IOException | IllegalArgumentException | UnsupportedOperationException ex) {
                            new Alert(Alert.AlertType.ERROR,
                                    "Could not open " + document.getName()
                                            + ". Check that the file still exists and has a default viewer.")
                                    .showAndWait();
                        }
                    });

                    documentsBox.getChildren().add(link);
                }
            }
            scholarshipLabel.setText("Scholarship: " + selected.getScholarshipName()); //shows the name of the scholarship
            studentLabel.setText("Student: " + selected.getStudentName() //shows the student with their id number adn major
                    + " | ID: " + selected.getStudentId()
                    + " | Major: " + selected.getMajor());

            statusLabel.setText("Status: " + selected.getStatus()); //status of the scholarship
            essayArea.setText(selected.getEssay());

            if(selected.getScore() == null) { //display if it has not been scored yet
                scoreLabel.setText("No score currently");
            }
            else {
                scoreLabel.setText("Score: " + selected.getScore());
            }

            commentLabel.setText("Comments: " + selected.getComments()); //any comments made on the scholarship are displayed

            if (selected.getScore() == null) {
                scoreField.setText("");
            } else {
                scoreField.setText(selected.getScore().toString());
            }
            commentField.setText(selected.getComments());
            messageLabel.setText("");
        });

        if (reviewerMode) { //the reviewer mode can input score and comments. administartors cannot
            //all this is needed to then chnage and add scores and comments by the scholarships reviewers
            Button saveButton = new Button("Save Review");
            details.getChildren().addAll(
                    new Label("Enter Score:"),
                    scoreField,
                    new Label("Enter Comments:"),
                    commentField,
                    saveButton,
                    messageLabel
            );
            saveButton.setOnAction(e -> { //really cool function learned :) saves the score and comments
                ReviewApplication selected = applicationList.getSelectionModel().getSelectedItem();
                if (selected == null) {
                    messageLabel.setText("Select an application first.");
                    return;
                }
                Integer newScore = selected.getScore();
                String scoreText = scoreField.getText().trim();
                if (!scoreText.isEmpty()) {
                    try {
                        newScore = Integer.parseInt(scoreText);
                    } catch (NumberFormatException ex) { //make sure that the user enters an actual score to the field
                        messageLabel.setText("Please enter a valid score.");
                        return;
                    }

                    if (newScore < 0) {
                        messageLabel.setText("Score cannot be negative.");
                        return;
                    }
                }
                selected.setScore(newScore);
                selected.setComments(commentField.getText());
                if ("Submitted".equals(selected.getStatus())) {
                    selected.setStatus("Under Review");
                }

                statusLabel.setText("Status: " + selected.getStatus());

                if (selected.getScore() == null) {
                    scoreLabel.setText("No score currently");
                } else {
                    scoreLabel.setText("Score: " + selected.getScore());
                }

                commentLabel.setText("Comments: " + selected.getComments());
                messageLabel.setText("Review saved.");
            });
        }

        HBox content = new HBox(20, applicationList, details);
        VBox page = new VBox(15, title, content);
        page.setPadding(new Insets(20));
        applicationList.getSelectionModel().selectFirst();
        return page;
    }
}
