package com.example.projectfile;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private VBox homeScreenDashboard;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to OOP Project!");
    }

    @FXML
    public void homeButtonClickOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void securityStaffButtonClickOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void securityManagerButtonClickOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void visitorButtonClickOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void ticketCounterStaffButtonClickOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void parkOwnerButtonClickOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void parkManagerButtonClickOnAction(ActionEvent actionEvent) {
    }
}
