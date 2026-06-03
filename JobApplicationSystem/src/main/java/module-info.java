module com.jobapp.jobapplicationsystem {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.jobapp.jobapplicationsystem to javafx.fxml;
    exports com.jobapp.jobapplicationsystem;
}