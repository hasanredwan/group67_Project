package com.example.projectfile;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;

public class parkOwnersController
{

    @javafx.fxml.FXML
    private AnchorPane parkOwnerDashboard;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal7ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal7.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal8ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal8.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal3ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal3.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal2ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal2.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal4ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal4.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void homeButtonClickOnAction(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal6ButtonOnClick(ActionEvent actionEvent) {try{
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal6.fxml"));
        Node node = fxmlLoader.load();
        parkOwnerDashboard.getChildren().setAll(node);

    }
    catch(Exception e){
        e.printStackTrace();

    }
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal5ButtonOnClick(ActionEvent actionEvent) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal5.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }
    }

    @javafx.fxml.FXML
    public void parkOwnerGoal1ButtonOnClick(ActionEvent actionEvent) {

        try{
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("parkOwnerGoal1.fxml"));
            Node node = fxmlLoader.load();
            parkOwnerDashboard.getChildren().setAll(node);

        }
        catch(Exception e){
            e.printStackTrace();

        }


    }
}