package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class SecurityZoneController
{
    @javafx.fxml.FXML
    private TableView<SecurityZone> zoneTV;
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TableColumn<SecurityZone, String> locationTC;
    @javafx.fxml.FXML
    private TextArea locationTA;
    @javafx.fxml.FXML
    private TableColumn<SecurityZone, String> nameTC;
    @javafx.fxml.FXML
    private TextField idTF;

    ArrayList<SecurityZone> securityZoneArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        locationTC.setCellValueFactory(new PropertyValueFactory<>("area"));

        this.showTV();
    }

    @javafx.fxml.FXML
    public void addZoneOA(ActionEvent actionEvent) {
        String id, name, location;

        id = idTF.getText();
        name = nameTF.getText();
        location = locationTA.getText();

        SecurityZone securityZone = new SecurityZone(id, name, location) ;
        Utils.writeSecurityZone(securityZone);
        this.showTV();
    }

    private void showTV() {
        zoneTV.getItems().clear();

        this.securityZoneArrayList = Utils.readSecurityZone();

        for (SecurityZone securityZone : securityZoneArrayList) {
            zoneTV.getItems().add(securityZone) ;
        }
    }
}