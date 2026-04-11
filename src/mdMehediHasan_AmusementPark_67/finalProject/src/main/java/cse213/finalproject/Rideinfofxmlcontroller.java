package cse213.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class Rideinfofxmlcontroller
{
    @javafx.fxml.FXML
    private Label selectridefxid;
    @javafx.fxml.FXML
    private Label rideinformationfxid;
    @javafx.fxml.FXML
    private Label ridedetailsfxid;
    @javafx.fxml.FXML
    private TableView<Ride> tableviewfxid;
    @javafx.fxml.FXML
    private ComboBox<Integer> selectridecb;
    @javafx.fxml.FXML
    private TableColumn <Ride,Integer>maxcapacityfx;
    @javafx.fxml.FXML
    private TableColumn<Ride,String> rulesfx;
    @javafx.fxml.FXML
    private TableColumn<Ride,Integer> minheightwaittimefxm;
    @javafx.fxml.FXML
    private TableColumn <Ride,String>ridenamefx;
    @javafx.fxml.FXML
    private TableColumn<Ride,Integer> rideid;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @Deprecated
    public void SkipOnAction(ActionEvent actionEvent) {
    }

    @Deprecated
    public void RefreshOnAction(ActionEvent actionEvent) {
    }

    @Deprecated
    public void skiponaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void refreshonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void BackHomeOnAction(ActionEvent actionEvent) throws IOException { FXMLLoader fxmlLoaders = new FXMLLoader(getClass().getResource("homePage.fxml"));
        Scene scene = new Scene(fxmlLoaders.load());
        Stage stage;
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();


    }

    @javafx.fxml.FXML
    public void kiponaction(ActionEvent actionEvent) {
    }
}