package com.example.projectfile.Akash;

import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.Objects;

public class OwnZoneInfoController
{
    @javafx.fxml.FXML
    private Label idL;
    @javafx.fxml.FXML
    private Label assignedL;
    @javafx.fxml.FXML
    private Label nameL;
    @javafx.fxml.FXML
    private Label zoneIDL;
    @javafx.fxml.FXML
    private Label zoneNameL;
    @javafx.fxml.FXML
    private Label zoneAreaL;
    @javafx.fxml.FXML
    private Label pNL;

    Security security = null;
    ArrayList<SecurityZone> securityZoneArrayList = new ArrayList<>();
    ArrayList<AssignSecurity> assignSecurityArrayList = new ArrayList<>();

    public void setSecurity(Security security) {
        this.security = security ;
        idL.setText(this.security.getId());
        nameL.setText(this.security.getName());
        pNL.setText(this.security.getPhone());

        AssignSecurity assigned = null;

        for (AssignSecurity assignSecurity: assignSecurityArrayList) {
            if (Objects.equals(assignSecurity.getSecurityID(), this.security.getId())) {
                assigned = assignSecurity;
                break;
            }
        }

        if (assigned != null) {
            for (SecurityZone securityZone : securityZoneArrayList) {
                if (Objects.equals(securityZone.getId(), assigned.getZoneID())) {
                    zoneIDL.setText(securityZone.getId());
                    zoneNameL.setText(securityZone.getName());
                    zoneAreaL.setText(securityZone.getArea());
                    int cnt = 0;

                    for (AssignSecurity assignSecurity : assignSecurityArrayList) {
                        if (Objects.equals(assignSecurity.getZoneID(), securityZone.getId())) {
                            cnt += 1;
                        }
                    }
                    assignedL.setText(Integer.toString(cnt));
                }
            }
        }
    }

    @javafx.fxml.FXML
    public void initialize() {
        this.securityZoneArrayList = Utils.readSecurityZone();
        this.assignSecurityArrayList = Utils.readAssignSecurity();
    }
}