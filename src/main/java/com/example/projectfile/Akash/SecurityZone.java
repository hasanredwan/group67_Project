package com.example.projectfile.Akash;

import java.io.Serializable;

public class SecurityZone implements Serializable {
    String id, name, area;

    public SecurityZone(String id, String name, String area) {
        this.id = id;
        this.name = name;
        this.area = area;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    @Override
    public String toString() {
        return "SecurityZone{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", area='" + area + '\'' +
                '}';
    }
}
