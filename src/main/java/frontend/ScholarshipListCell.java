package frontend;

import backend.Scholarship;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.*;



public class ScholarshipListCell extends ListCell<Scholarship> {
    private String appFont = "System"; // font to
    private VBox mainVbox;
    private Label scholarshipTitle = new Label();
    private HBox mainHbox;

    private VBox scholarshipAmountCol;
    private final Text scholarshipAmountLabel = new Text("AMOUNT");
    private Text scholarshipAmount = new Text();

    private VBox organizationCol;
    private final Text organizationText = new Text("ORGANIZATION");
    private Text organizationName = new Text();

    private VBox dateCol;;
    private final Text applicationPeriodLabel = new Text("APPLY BETWEEN");
    private Text applicationPeriod = new Text();

    private VBox statusCol;
    private final Text applicationStatusLabel = new Text("STATUS");
    private Text applicationStatus = new Text();

    public ScholarshipListCell() {
        super();

        scholarshipTitle.setFont(Font.font(appFont, FontWeight.BOLD, 18));
        scholarshipTitle.setStyle("-fx-text-fill: black");

        scholarshipAmountCol = new VBox(scholarshipAmountLabel, scholarshipAmount);
        scholarshipAmountLabel.setFont(Font.font(appFont, 10));
        scholarshipAmount.setFont(Font.font(appFont, FontWeight.BOLD, 16));

        organizationCol = new VBox(organizationText, organizationName);
        organizationName.setFont(Font.font(appFont, 16));

        dateCol = new VBox(applicationPeriodLabel, applicationPeriod, applicationStatusLabel, applicationStatus);
        applicationPeriod.setFont(Font.font(appFont, 16));

        statusCol = new VBox(applicationStatusLabel, applicationStatus);
        applicationStatus.setFont(Font.font(appFont, 16));

        mainHbox = new HBox(scholarshipAmountCol, organizationCol, dateCol,  statusCol);
        HBox.setHgrow(scholarshipAmountCol, Priority.ALWAYS);
        HBox.setHgrow(dateCol, Priority.ALWAYS);
        HBox.setHgrow(organizationCol, Priority.ALWAYS);

        mainVbox = new VBox(10, scholarshipTitle, mainHbox);
        mainVbox.setAlignment(Pos.CENTER);
    }

    @Override
    protected void updateItem(Scholarship shcolarshipItem, boolean empty) {
        super.updateItem(shcolarshipItem, empty);

        if (empty || shcolarshipItem == null) {
            setText(null);
            setGraphic(null);
        }
        else {
            setText(null);
            scholarshipTitle.setText(shcolarshipItem.getScholarshipName());
            scholarshipAmount.setText(shcolarshipItem.getScholarshipAward());
            organizationName.setText(shcolarshipItem.getOrganizationName());
            applicationPeriod.setText(shcolarshipItem.getApplicationStartDate() + " - " + shcolarshipItem.getApplicationEndDate());
            applicationStatus.setText(shcolarshipItem.isScholarshipOpoen());
            setGraphic(mainVbox);
        }
    }
}
