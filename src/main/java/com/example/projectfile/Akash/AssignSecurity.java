package com.example.projectfile.Akash;

import java.io.Serializable;

public class AssignSecurity implements Serializable {
    String id, zoneID, securityID;

    public AssignSecurity(String id, String zoneID, String securityID) {
        this.id = id;
        this.zoneID = zoneID;
        this.securityID = securityID;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getZoneID() {
        return zoneID;
    }

    public void setZoneID(String zoneID) {
        this.zoneID = zoneID;
    }

    public String getSecurityID() {
        return securityID;
    }

    public void setSecurityID(String securityID) {
        this.securityID = securityID;
    }

    @Override
    public String toString() {
        return "AssignSecurity{" +
                "zoneID='" + zoneID + '\'' +
                ", securityID='" + securityID + '\'' +
                '}';
    }
}
