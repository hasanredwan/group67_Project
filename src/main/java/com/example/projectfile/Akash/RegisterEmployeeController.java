package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class RegisterEmployeeController
{
    @javafx.fxml.FXML
    private Label idL;
    @javafx.fxml.FXML
    private TextField nameTF;
    @javafx.fxml.FXML
    private TextField pNTF;
    @javafx.fxml.FXML
    private TableColumn<Security, String> nameTC;
    @javafx.fxml.FXML
    private TableColumn<Security, String> idTC;
    @javafx.fxml.FXML
    private TableView<Security> securityTV;

    ArrayList<Security> securityArrayList = new ArrayList<>();
    @javafx.fxml.FXML
    private DatePicker dobDP;

    @javafx.fxml.FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));

        idL.setText(Utils.autoGenerateID());

        this.showTV();
    }

    @javafx.fxml.FXML
    public void addEmployeeOA(ActionEvent actionEvent) {
        String id, name, phone ;
        LocalDate dob ;

        id = idL.getText();
        name = nameTF.getText();
        phone = pNTF.getText();
        dob = dobDP.getValue();

        Security security = new Security(id, name, "1234", phone, dob);
        Utils.writeSecurity(security);
        this.showTV();
    }

    private void showTV() {
        securityTV.getItems().clear();

        this.securityArrayList = Utils.readSecurity();

        for (Security security : securityArrayList) {
            securityTV.getItems().add(security) ;
        }
    }
}