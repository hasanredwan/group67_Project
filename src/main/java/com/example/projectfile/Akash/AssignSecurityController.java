package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class AssignSecurityController
{
    @javafx.fxml.FXML
    private ComboBox<String> zoneCB;
    @javafx.fxml.FXML
    private TableView<AssignSecurity> assignTV;
    @javafx.fxml.FXML
    private TableColumn<AssignSecurity, String> zoneTC;
    @javafx.fxml.FXML
    private TableColumn<AssignSecurity, String> idTC;
    @javafx.fxml.FXML
    private ComboBox<String> securityCB;
    @javafx.fxml.FXML
    private TableColumn<AssignSecurity, String> securityTC;

    ArrayList<AssignSecurity> assignSecurityArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        zoneTC.setCellValueFactory(new PropertyValueFactory<>("zoneID"));
        securityTC.setCellValueFactory(new PropertyValueFactory<>("securityID"));

        zoneCB.getItems().addAll(Utils.readSecurityZoneID()) ;
        securityCB.getItems().addAll(Utils.readSecurityID()) ;

        this.showTV();
    }

    @javafx.fxml.FXML
    public void assignOA(ActionEvent actionEvent) {
        String id, zoneID, securityID;

        id = Utils.autoGenerateID();
        zoneID = zoneCB.getValue();
        securityID = securityCB.getValue();

        AssignSecurity assignSecurity = new AssignSecurity(id, zoneID, securityID);
        Utils.writeAssignSecurity(assignSecurity);
        this.showTV();
    }

    private void showTV() {
        assignTV.getItems().clear();

        this.assignSecurityArrayList = Utils.readAssignSecurity();

        for (AssignSecurity assignSecurity : assignSecurityArrayList) {
            assignTV.getItems().add(assignSecurity) ;
        }
    }
}