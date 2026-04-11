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

public class PurchasefoodController
{
    @javafx.fxml.FXML
    private Label totalpricefx;
    @javafx.fxml.FXML
    private Label PharchaseFoodFx;
    @javafx.fxml.FXML
    private TableView<FoodOrder> tableviewfx;
    @javafx.fxml.FXML
    private ComboBox<String> categorySelectionfx;
    @javafx.fxml.FXML
    private TableColumn <FoodOrder,Integer>orderid;
    @javafx.fxml.FXML
    private TableColumn<FoodOrder,Integer>Totalpricefx;
    @javafx.fxml.FXML
    private TableColumn <FoodOrder,String>orderStatus;
    @javafx.fxml.FXML
    private TableColumn<FoodOrder,String> itemlistfx;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void addcartonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void payOnaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void placeorderonaction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void BackHomeOnaction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoaders = new FXMLLoader(getClass().getResource("homePage.fxml"));
        Scene scene = new Scene(fxmlLoaders.load());
        Stage stage;
        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }
}