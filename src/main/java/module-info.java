module com.example.projectfile {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.projectfile to javafx.fxml;
    exports com.example.projectfile;
}