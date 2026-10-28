module com.example.sfwe_301_project {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sfwe_301_project to javafx.fxml;
    exports com.example.sfwe_301_project;
}