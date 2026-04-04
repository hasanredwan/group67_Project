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
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal2.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML
    public void parkManagerGoal1ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal1.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML
    public void parkManagerGoal3ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal3.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML
    public void parkManagerGoal6ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal6.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML
    public void parkManagerGoal7ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal7.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML
    public void parkManagerGoal8ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal8.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML
    public void parkManagerGoal5ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal5.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

    }

    @javafx.fxml.FXML
    public void parkManagerGoal4ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkManagerGoal4.fxml"));
            Node node = fxmlLoader.load();
            homeScreenDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }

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