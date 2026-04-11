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

public class ViewparkController
{
    @javafx.fxml.FXML
    private Label viewparkfx;
    @javafx.fxml.FXML
    private TableColumn<Park,Float> pricefx;
    @javafx.fxml.FXML
    private TableColumn<Park,String> typepackege;
    @javafx.fxml.FXML
    private ComboBox<String> packageTypefx;
    @javafx.fxml.FXML
    private TableView<Park> tableviewfx;
    @javafx.fxml.FXML
    private TableColumn<Park,Integer> packegefx;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void priceOnaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void BackHomeButton(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoaders = new FXMLLoader(getClass().getResource("homePage.fxml"));
        Scene scene = new Scene(fxmlLoaders.load());
        Stage stage;
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}