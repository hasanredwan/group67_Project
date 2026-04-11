package cse213.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class EventController {
    @javafx.fxml.FXML
    private Label eventshowfxid;
    @javafx.fxml.FXML
    private TableView <EventShow>tableviewfxid;
    @javafx.fxml.FXML
    private Label messagefxid;
    @javafx.fxml.FXML
    private ComboBox<String> showdetailsfx;
    @javafx.fxml.FXML
    private TableColumn <EventShow,String>categoryfxid1;
    @javafx.fxml.FXML
    private TextArea textareafxid;
    @javafx.fxml.FXML
    private TableColumn<EventShow,String> schedule;
    @javafx.fxml.FXML
    private TableColumn<EventController,String> Eventname;
    @javafx.fxml.FXML
    private TableColumn<EventShow,Integer> EventID;
    @javafx.fxml.FXML
    private TableColumn<EventShow,String>venuefx;
    @javafx.fxml.FXML
    private TableColumn<EventShow,String> viewfxid1;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void bookonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void selectonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewdetailsonaction(ActionEvent actionEvent) {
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