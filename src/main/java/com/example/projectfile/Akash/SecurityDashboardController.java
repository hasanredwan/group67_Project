package com.example.projectfile.Akash;

import com.example.projectfile.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class SecurityDashboardController
{
    @javafx.fxml.FXML
    private Label nameL;
    @javafx.fxml.FXML
    private BorderPane securityBP;
    @javafx.fxml.FXML
    private Label pNL;

    Security security = null;

    public void setSecurity(Security security) {
        this.security = security;
        nameL.setText(this.security.getName());
        pNL.setText(this.security.getPhone());
    }

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void signoutOA(ActionEvent actionEvent) throws IOException {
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
    public void zoneOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/OwnZoneInfo.fxml"));
        root = fxmlLoader.load();

        OwnZoneInfoController ozc = fxmlLoader.getController();
        ozc.setSecurity(this.security);

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void editReportOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityEditReport.fxml"));
        root = fxmlLoader.load();

        SecurityEditReportController serc = fxmlLoader.getController();
        serc.setSecurity(this.security);

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void securityZonesOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityZonesInfo.fxml"));
        root = fxmlLoader.load();

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void staffReportOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityGenerateReport.fxml"));
        root = fxmlLoader.load();

        SecurityGenerateReportController sgrc = fxmlLoader.getController();
        sgrc.setSecurity(this.security);
        sgrc.setType("Staff Report");

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void visitorOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/MonitorVisitor.fxml"));
        root = fxmlLoader.load();

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void visitorReportOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityGenerateReport.fxml"));
        root = fxmlLoader.load();

        SecurityGenerateReportController sgrc = fxmlLoader.getController();
        sgrc.setSecurity(this.security);
        sgrc.setType("Visitor Report");

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void incidenceReportOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityGenerateReport.fxml"));
        root = fxmlLoader.load();

        SecurityGenerateReportController sgrc = fxmlLoader.getController();
        sgrc.setSecurity(this.security);
        sgrc.setType("Incidence Report");

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void deleteReportOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityDeleteReport.fxml"));
        root = fxmlLoader.load();

        SecurityDeleteReportController sdrc = fxmlLoader.getController();
        sdrc.setSecurity(this.security);

        securityBP.setCenter(root);
    }

    @javafx.fxml.FXML
    public void dashboardOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityDashboard.fxml"));
        root = fxmlLoader.load();

        SecurityDashboardController sdc = fxmlLoader.getController();
        sdc.setSecurity(this.security);

        Scene scene = new Scene(root) ;
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Security");
        stage.show();
    }
}