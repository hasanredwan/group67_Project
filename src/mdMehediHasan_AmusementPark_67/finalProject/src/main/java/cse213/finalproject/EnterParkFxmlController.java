package cse213.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class EnterParkFxmlController
{
    @javafx.fxml.FXML
    private Label arrivalentrygatefxid;
    @javafx.fxml.FXML
    private Label ticketidfxid;
    @javafx.fxml.FXML
    private Label namefxid;
    @javafx.fxml.FXML
    private Label enterparkfxid;
    @javafx.fxml.FXML
    private Label maingatefxid;
    @javafx.fxml.FXML
    private TextField nametextfield;
    @javafx.fxml.FXML
    private Label ticketstatusfxid;
    @javafx.fxml.FXML
    private TextField ticketidtextfieldfxid;
    @javafx.fxml.FXML
    private Label enterticketfxid;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void enteronaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void verifyonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backhomeOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoaders = new FXMLLoader(getClass().getResource("homePage.fxml"));
        Scene scene = new Scene(fxmlLoaders.load());
        Stage stage;
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();




    }
}