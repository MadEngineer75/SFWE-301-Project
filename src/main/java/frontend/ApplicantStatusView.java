package frontend;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.util.List;


public class ApplicantStatusView {//for the applicant to see
    public VBox showApplicantStatus(List<ReviewApplication> applications)   {
        Label title = new Label ("Applicant Dashboard");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;"); //same as in ReveiewAPplications

        VBox applicationBox = new VBox(12);
        applicationBox.setPadding(new Insets(15));
        VBox notificationBox = new VBox(12);
        notificationBox.setPadding(new Insets(15));

        for (int i=0; i < applications.size();++i)  {
            ReviewApplication application= applications.get(i);
            Label scholarshipLabel = new Label("SCholarship: " + application.getScholarshipName());
            Label statusLabel = new Label("Status: " + application.getStatus());

            applicationBox.getChildren().addAll(scholarshipLabel,statusLabel);
            //if application is under review the stduent has that notification
            if(application.getStatus().equals("Under Review"))  {
                Label statusNotification = new Label("Status Update: " + application.getScholarshipName() + ": " + application.getStatus());
                notificationBox.getChildren().add(statusNotification);
            }
        }
        //need a notificaiton or the deadline
        if(!applications.isEmpty()) { //if theres an app
            ReviewApplication firstApplication = applications.get(0);//gets the first app
            Label deadline = new Label("Deadline: " + firstApplication.getScholarshipName() + ": " + firstApplication.getDeadline());
            notificationBox.getChildren().add(deadline); //add the deadline to the noti
        }
        Tab applicationTab = new Tab("My Applications", applicationBox);
        Tab notificationTab = new Tab("Notifications", notificationBox);

        applicationTab.setClosable(false);
        notificationTab.setClosable(false);
        TabPane tabs = new TabPane(applicationTab, notificationTab);
        VBox page = new VBox(10, tabs);
        return page;
    }
}
