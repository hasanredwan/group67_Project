package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.Objects;

public class MonitorSecurityController
{
    @javafx.fxml.FXML
    private TableView<Security> securityTV;
    @javafx.fxml.FXML
    private TableColumn<Security, String> nameTC;
    @javafx.fxml.FXML
    private TableColumn<Security, String> pNTC;
    @javafx.fxml.FXML
    private Label nameL;
    @javafx.fxml.FXML
    private ComboBox<String > idCB;
    @javafx.fxml.FXML
    private TableColumn<Security, String> idTC;
    @javafx.fxml.FXML
    private Label pNL;
    @javafx.fxml.FXML
    private Label assignZoneL;

    ArrayList<Security> securityArrayList = new ArrayList<>();
    ArrayList<AssignSecurity> assignSecurityArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        pNTC.setCellValueFactory(new PropertyValueFactory<>("phone"));

        idCB.getItems().addAll(Utils.readSecurityID());

        this.securityArrayList = Utils.readSecurity();
        this.assignSecurityArrayList = Utils.readAssignSecurity();

        securityTV.getItems().addAll(this.securityArrayList) ;
    }

    @javafx.fxml.FXML
    public void idOA(ActionEvent actionEvent) {
        String id = idCB.getValue();

        for (Security security: securityArrayList) {
            if (Objects.equals(security.getId(), id)) {
                nameL.setText(security.getName());
                pNL.setText(security.getPhone());
                break;
            }
        }

        for (AssignSecurity assignSecurity: assignSecurityArrayList) {
            if (Objects.equals(assignSecurity.getSecurityID(), id)) {
                assignZoneL.setText(assignSecurity.getZoneID());
                break;
            }
        }
    }
}