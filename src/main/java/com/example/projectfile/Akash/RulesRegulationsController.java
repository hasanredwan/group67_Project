package com.example.projectfile.Akash;

import javafx.event.ActionEvent;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class RulesRegulationsController
{
    @javafx.fxml.FXML
    private TextArea rulesTA;
    @javafx.fxml.FXML
    private TextArea descriptionTA;
    @javafx.fxml.FXML
    private TextField titleTF;

    ArrayList<RulesRegulations> rulesRegulationsArrayList = new ArrayList<>() ;

    @javafx.fxml.FXML
    public void initialize() {
        this.showRules();
    }

    @javafx.fxml.FXML
    public void addOA(ActionEvent actionEvent) {
        String title, description;

        title = titleTF.getText() ;
        description = descriptionTA.getText() ;

        RulesRegulations rulesRegulations = new RulesRegulations(title, description) ;

        Utils.writeRulesRegulations(rulesRegulations);
        this.showRules();
    }

    private void showRules() {
        this.rulesRegulationsArrayList = Utils.readRulesRegulations();
        rulesTA.setText("");

        String rules = "";

        for (RulesRegulations rulesRegulations: rulesRegulationsArrayList) {
            rules += rulesRegulations.toString();
        }

        rulesTA.setText(rules);
    }
}