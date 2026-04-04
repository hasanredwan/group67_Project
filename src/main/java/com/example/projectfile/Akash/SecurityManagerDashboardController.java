package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import com.example.projectfile.HelloApplication;

import java.io.IOException;

public class SecurityManagerDashboardController
{
    @javafx.fxml.FXML
    private Label idL;
    @javafx.fxml.FXML
    private Label dojL;
    @javafx.fxml.FXML
    private Label nameL;
    @javafx.fxml.FXML
    private Label dobL;
    @javafx.fxml.FXML
    private BorderPane securityManagerBP;

    SecurityManager securityManager = null ;

    public void setSecurityManager (SecurityManager securityManager) {
        this.securityManager = securityManager ;
        idL.setText(this.securityManager.getId());
        nameL.setText(this.securityManager.getName());
        dobL.setText(this.securityManager.getDob().toString());
        dojL.setText(this.securityManager.getDoj().toString());
    }

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void signOutOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login.fxml"));
        root = fxmlLoader.load();

        Scene scene = new Scene(root) ;
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
    }

    @javafx.fxml.FXML
    public void securityZonesOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityZone.fxml"));
        root = fxmlLoader.load();

        securityManagerBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void addEmployeeOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/RegisterEmployee.fxml"));
        root = fxmlLoader.load();

        securityManagerBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void assignSecurityOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/AssignSecurity.fxml"));
        root = fxmlLoader.load();

        securityManagerBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void monitorVisitorOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/MonitorVisitor.fxml"));
        root = fxmlLoader.load();

        securityManagerBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void reviewReportOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/ReviewReport.fxml"));
        root = fxmlLoader.load();

        securityManagerBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void generateReportOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/GenerateSecurityReport.fxml"));
        root = fxmlLoader.load();

        GenerateSecurityReportController gsrc = fxmlLoader.getController();
        gsrc.setSecurityManager(this.securityManager);

        securityManagerBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void rulesRegulationsOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/Rules&Regulations.fxml"));
        root = fxmlLoader.load();

        securityManagerBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void dashboardOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityManagerDashboard.fxml"));
        root = fxmlLoader.load();

        SecurityManagerDashboardController smdc = fxmlLoader.getController();
        smdc.setSecurityManager(this.securityManager);

        Scene scene = new Scene(root) ;
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Security Manager");
        stage.show();
    }

    @javafx.fxml.FXML
    public void monitorSecurityOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/MonitorSecurity.fxml"));
        root = fxmlLoader.load();

        securityManagerBP.setCenter(root);
    }
}