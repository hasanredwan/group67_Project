package com.example.projectfile;

import com.example.projectfile.Akash.Security;
import com.example.projectfile.Akash.SecurityManager;
import com.example.projectfile.Akash.Utils;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Objects;

public class CreateAccountController
{
    @javafx.fxml.FXML
    private Label idL;
    @javafx.fxml.FXML
    private TextField nametf;
    @javafx.fxml.FXML
    private TextField pNTF;
    @javafx.fxml.FXML
    private PasswordField passwordPF;
    @javafx.fxml.FXML
    private ComboBox<String> typeCB;
    @javafx.fxml.FXML
    private Label outputL;
    @javafx.fxml.FXML
    private DatePicker dobDP;

    @javafx.fxml.FXML
    public void initialize() {
        typeCB.getItems().addAll("Security Manager");
        idL.setText(Utils.autoGenerateID());
    }

    @javafx.fxml.FXML
    public void createAccountOA(ActionEvent actionEvent) {
        String id, name, password, phone;
        LocalDate dob, doj;

        String type = typeCB.getValue();

        id = idL.getText();
        name = nametf.getText();
        phone = pNTF.getText();
        dob = dobDP.getValue();
        password = passwordPF.getText();

        if (Objects.equals(type, "Security Manager")) {
            SecurityManager securityManager = new SecurityManager(id, name, password, phone, dob);
            Utils.writeSecurityManager(securityManager);
            outputL.setText(securityManager.toString());
        }
    }

    @javafx.fxml.FXML
    public void loginOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login.fxml"));
        root = fxmlLoader.load();

        Scene scene = new Scene(root) ;
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
    }
}