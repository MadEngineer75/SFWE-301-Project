package frontend;

import backend.Scholarship;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

public class ScholarshipListCell extends ListCell<Scholarship> {
    private VBox mainVbox;
    private Label scholarshipTitle = new Label();
    private HBox mainHbox;

    private VBox scholarshipAmountCol;
    private TextFlow scholarshipAmountFlow;
    private final Text scholarshipAmountLabel = new Text("AMOUNT");
    private Text scholarshipAmount = new Text();

    private VBox organizationCol;
    private TextFlow organizationFlow;
    private final Text organizationText = new Text("ORGANIZATION");
    private Text organizationName = new Text();

    private VBox dateAndStatusCol;
    private TextFlow dateAndStatusFlow;
    private final Text applicationPeriodLabel = new Text("APPLY BETWEEN");
    private Text applicationPeriod = new Text();
    private final Text applicationStatusLabel = new Text("STATUS");
    private Text applicationStatus = new Text();

    public ScholarshipListCell() {
        super();

        scholarshipAmountCol = new VBox(scholarshipAmountLabel, scholarshipAmount);
        scholarshipAmountFlow = new TextFlow(scholarshipAmountCol);

        organizationCol = new VBox(organizationText, organizationName);
        organizationFlow = new TextFlow(organizationCol);

        dateAndStatusCol = new VBox(applicationPeriodLabel, applicationPeriod, applicationStatusLabel, applicationStatus);
        dateAndStatusFlow = new TextFlow(dateAndStatusCol);

        mainHbox = new HBox(scholarshipAmountFlow, organizationFlow, dateAndStatusFlow);
        mainVbox = new VBox(scholarshipTitle, mainHbox);
    }

    @Override
    protected void updateItem(Scholarship item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
        }
        else {
            setText(null);
            scholarshipTitle.setText(item.getScholarshipName());
            scholarshipAmount.setText(item.getScholarshipAward());
            organizationName.setText(item.getOrganizationName());
            applicationPeriod.setText(item.getApplicationStartDate() + " - " + item.getApplicationEndDate());
            applicationStatus.setText(item.isScholarshipOpoen());
            setGraphic(mainVbox);
        }
    }
}
