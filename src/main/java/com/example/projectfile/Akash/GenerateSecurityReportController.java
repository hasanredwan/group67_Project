package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
public class GenerateSecurityReportController
{
    @javafx.fxml.FXML
    private ComboBox<String> typeCB;
    @javafx.fxml.FXML
    private TextArea descriptionTA;
    @javafx.fxml.FXML
    private TextField subjectIDTF;

    SecurityManager securityManager = null;

    public void setSecurityManager(SecurityManager securitymanager) {
        this.securityManager = securitymanager;
    }

    @javafx.fxml.FXML
    public void initialize() {
        typeCB.getItems().addAll("Staff Report", "Visitor Report", "Incidence Report");
    }

    @javafx.fxml.FXML
    public void sendOA(ActionEvent actionEvent) {
        String reportID, subjectID, type, description;

        reportID = Utils.autoGenerateID();

        subjectID = subjectIDTF.getText();
        type = typeCB.getValue();
        description = descriptionTA.getText();

        SecurityReport securityReport = new SecurityReport(reportID, this.securityManager.getId(), "", type, description);
        Utils.writeSecurityReport(securityReport);
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Send Report");
        alert.setContentText("Send your report.");
        alert.showAndWait();
    }
}