module com.example.projectfile {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.projectfile to javafx.fxml;
    exports com.example.projectfile;
}