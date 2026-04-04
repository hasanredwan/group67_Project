package com.example.projectfile;

import com.example.projectfile.Akash.SecurityDashboardController;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import com.example.projectfile.Akash.Security;
import com.example.projectfile.Akash.SecurityManager;
import com.example.projectfile.Akash.SecurityDashboardController;
import com.example.projectfile.Akash.SecurityManagerDashboardController;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class LoginController
{
    @javafx.fxml.FXML
    private PasswordField passwordPF;
    @javafx.fxml.FXML
    private ComboBox<String> typeCB;
    @javafx.fxml.FXML
    private TextField idTF;

    ArrayList<SecurityManager> securityManagerArrayList = new ArrayList<>() ;
    ArrayList<Security> securityArrayList = new ArrayList<>() ;

    @javafx.fxml.FXML
    public void initialize() {
        typeCB.getItems().addAll("Security Manager", "Security");

        securityManagerArrayList.add(new SecurityManager("1111", "Security Manager 1", "1234", "01234567890", LocalDate.of(2000, 4, 15)));
        securityArrayList.add(new Security("2222", "Security 1", "1234", "01234567890", LocalDate.of(2000, 4, 15)));
    }

    @javafx.fxml.FXML
    public void createAccountOA(ActionEvent actionEvent) throws IOException {
        Parent root = null ;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CreateAccount.fxml"));
        root = fxmlLoader.load();

        Scene scene = new Scene(root) ;
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Create Account");
        stage.show();
    }

    @javafx.fxml.FXML
    public void loginOA(ActionEvent actionEvent) throws IOException {
        String id = idTF.getText() ;
        String password = passwordPF.getText() ;
        String type = typeCB.getValue() ;

        String title = "Security Manager" ;

        Parent root = null ;
        if (Objects.equals(type, "Security Manager")) {
            for (SecurityManager securityManager: securityManagerArrayList) {
                if (Objects.equals(securityManager.getId(), id) && Objects.equals(securityManager.getPassword(), password)) {
                    title = "Security Manager" ;
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityManagerDashboard.fxml"));
                    root = fxmlLoader.load();
                    SecurityManagerDashboardController smc = fxmlLoader.getController();
                    smc.setSecurityManager(securityManager);
                    break;
                }
            }
        } else if (Objects.equals(type, "Security")) {
            for (Security security: securityArrayList) {
                if (Objects.equals(security.getId(), id) && Objects.equals(security.getPassword(), password)) {
                    title = "Security" ;
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Akash/SecurityDashboard.fxml"));
                    root = fxmlLoader.load();
                    SecurityDashboardController sdc = fxmlLoader.getController();
                    sdc.setSecurity(security);
                    break;
                }
            }

        }
        if (root != null) {
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle(title);
            stage.show();
        }
        else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Credentials");
            alert.setContentText("Check you ID & Password again.");
            alert.showAndWait();
        }
    }
}