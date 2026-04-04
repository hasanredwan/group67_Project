package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class SecurityGenerateReportController
{
    @javafx.fxml.FXML
    private Label dateL;
    @javafx.fxml.FXML
    private Label typeL;
    @javafx.fxml.FXML
    private TextField idTF;
    @javafx.fxml.FXML
    private TextArea descriptionTA;

    Security security = null;

    public void setSecurity(Security security) {
        this.security = security;
    }

    public void setType(String type) {
        typeL.setText(type);
    }

    @javafx.fxml.FXML
    public void initialize() {
        dateL.setText(LocalDate.now().toString());
    }

    @javafx.fxml.FXML
    public void sendOA(ActionEvent actionEvent) {
        String reportID, subjectID, type, description;

        reportID = Utils.autoGenerateID();
        subjectID = idTF.getText();
        type = typeL.getText();
        description = descriptionTA.getText();

        SecurityReport securityReport = new SecurityReport(reportID, this.security.getId(), subjectID, type, description) ;
        Utils.writeSecurityReport(securityReport);

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION) ;
        alert.setTitle("Send" + type);
        alert.setContentText("Send your " + type);
        alert.showAndWait();
    }
}