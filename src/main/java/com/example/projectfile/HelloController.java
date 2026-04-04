package com.example.projectfile;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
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
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ParkOwnersGoals.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    public void parkManagerButtonClickOnAction(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ParkManagerGoals.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
