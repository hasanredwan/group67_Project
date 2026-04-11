package cse213.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class EnjoyRideController
{
    @javafx.fxml.FXML
    private Label enjoyridefxml;
    @javafx.fxml.FXML
    private Label messagetextfield;
    @javafx.fxml.FXML
    private TextField enteryourticketnumbrttextfield;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void ticketnumberbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void BackhomeOnaction(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoaders = new FXMLLoader(getClass().getResource("homePage.fxml"));
        Scene scene = new Scene(fxmlLoaders.load());
        Stage stage;
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();


    }
}