package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.Objects;

public class ReviewReportController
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

    ArrayList<SecurityReport> securityReportArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        this.readReportID();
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

    @javafx.fxml.FXML
    public void reviewdOA(ActionEvent actionEvent) {
        String reportID = reportIDCB.getValue();

        for (SecurityReport securityReport: securityReportArrayList) {
            if (Objects.equals(securityReport.getReportID(), reportID)) {
                securityReport.setStatus("reviewed");
                Utils.updateSecurityReport(securityReport);
                break;
            }
        }
    }

    private void readReportID() {
        this.securityReportArrayList = Utils.readSecurityReport();
        reportIDCB.getItems().clear();

        for (SecurityReport securityReport: securityReportArrayList) {
            if (Objects.equals(securityReport.getStatus(), "pending")) {
                reportIDCB.getItems().add(securityReport.getReportID());
            }
        }
    }
}