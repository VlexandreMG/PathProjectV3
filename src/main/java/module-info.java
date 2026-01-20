module com.jak.pathprojectv3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.jak.pathprojectv3 to javafx.fxml;
    exports com.jak.pathprojectv3;
}