package cse213.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.attribute.UserDefinedFileAttributeView;

public class HelprequestController
{
    @javafx.fxml.FXML
    private TextField enterissuewtitltletxfield;
    @javafx.fxml.FXML
    private TextArea textareafxid;
    @javafx.fxml.FXML
    private TableView<HelpRequest> tableviewfxid;
    @javafx.fxml.FXML
    private TableColumn <HelpRequest,String>nametablefx;
    @javafx.fxml.FXML
    private TableColumn <HelpRequest,String>nameidfx;
    @javafx.fxml.FXML
    private ComboBox <String>selectissuetypeCB;
    @javafx.fxml.FXML
    private Label helprequestfx;
    @javafx.fxml.FXML
    private TableColumn<HelpRequest,String> issuefx;
    @javafx.fxml.FXML
    private Label statusfxid;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void Submitrequestonaction(ActionEvent actionEvent) {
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