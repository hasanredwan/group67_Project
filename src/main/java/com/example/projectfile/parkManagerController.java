package com.example.projectfile;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;

public class parkManagerController {

    @javafx.fxml.FXML
    private AnchorPane homeScreenDashboard;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal2ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal1ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal3ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal6ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal7ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal8ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal5ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void parkManagerGoal4ButtonOnClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void homeButtonClickOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}