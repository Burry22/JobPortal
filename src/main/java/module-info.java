module com.project.jobportal {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.project.jobportal to javafx.fxml;
    exports com.project.jobportal;
}