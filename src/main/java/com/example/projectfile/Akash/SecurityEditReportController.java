package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.Objects;

public class SecurityEditReportController
{
    @javafx.fxml.FXML
    private Label dateL;
    @javafx.fxml.FXML
    private ComboBox<String> reportIDCB;
    @javafx.fxml.FXML
    private Label typeL;
    @javafx.fxml.FXML
    private Label subjectIDL;
    @javafx.fxml.FXML
    private TextArea descriptionTA;

    Security security = null;
    ArrayList<SecurityReport> securityReportArrayList = new ArrayList<>();

    public void setSecurity(Security security) {
        this.security = security;

        this.securityReportArrayList = Utils.readSecurityReport();

        for (SecurityReport securityReport: securityReportArrayList) {
            if (Objects.equals(securityReport.getReportedID(), this.security.getId()) && Objects.equals(securityReport.getStatus(), "pending")) {
                reportIDCB.getItems().add(securityReport.getReportID());
            }
        }
    }

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void updateOA(ActionEvent actionEvent) {
        String reportID = reportIDCB.getValue();

        for (SecurityReport securityReport: securityReportArrayList) {
            if (Objects.equals(securityReport.getReportID(), reportID)) {
                securityReport.setDescription(descriptionTA.getText());
                Utils.updateSecurityReport(securityReport);
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Update Report");
                alert.setContentText("Update your report.");
                alert.showAndWait();
                break;
            }
        }
    }

    @javafx.fxml.FXML
    public void reportIDOA(ActionEvent actionEvent) {
        String reportID = reportIDCB.getValue();

        for (SecurityReport securityReport: securityReportArrayList) {
            if (Objects.equals(securityReport.getReportID(), reportID)) {
                subjectIDL.setText(securityReport.getSubjectID());
                typeL.setText(securityReport.getType());
                dateL.setText(securityReport.getTimestamp().toString());
                descriptionTA.setText(securityReport.getDescription());
                break;
            }
        }
    }
}