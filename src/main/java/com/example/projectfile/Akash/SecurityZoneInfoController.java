package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.Objects;

public class SecurityZoneInfoController
{
    @javafx.fxml.FXML
    private TableView<SecurityZone> zoneTV;
    @javafx.fxml.FXML
    private Label assignedL;
    @javafx.fxml.FXML
    private Label areaL;
    @javafx.fxml.FXML
    private TableColumn<SecurityZone, String> nameTC;
    @javafx.fxml.FXML
    private Label nameL;
    @javafx.fxml.FXML
    private ComboBox<String> idCB;
    @javafx.fxml.FXML
    private TableColumn<SecurityZone, String> idTC;

    ArrayList<SecurityZone> securityZoneArrayList = new ArrayList<>();
    ArrayList<AssignSecurity> assignSecurityArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        this.securityZoneArrayList = Utils.readSecurityZone();
        zoneTV.getItems().addAll(this.securityZoneArrayList);

        this.assignSecurityArrayList = Utils.readAssignSecurity();

        idTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));

        idCB.getItems().addAll(Utils.readSecurityZoneID());
    }

    @javafx.fxml.FXML
    public void idOA(ActionEvent actionEvent) {
        String id = idCB.getValue();

        for (SecurityZone securityZone: securityZoneArrayList) {
            if (Objects.equals(securityZone.getId(), id)) {
                nameL.setText(securityZone.getName());
                areaL.setText(securityZone.getArea());
                int cnt = 0;

                for(AssignSecurity assignSecurity: assignSecurityArrayList) {
                    if (Objects.equals(assignSecurity.getZoneID(), securityZone.getId())) {
                        cnt += 1;
                    }
                }
                assignedL.setText(Integer.toString(cnt));
            }
        }
    }
}