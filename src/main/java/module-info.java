module com.example.projectfile {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires jdk.jshell;


    opens com.example.projectfile to javafx.fxml;

    opens com.example.projectfile.Akash to javafx.fxml, javafx.base;

    exports com.example.projectfile;
}