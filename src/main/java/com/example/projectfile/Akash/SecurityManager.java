package com.example.projectfile.Akash;

import java.io.Serializable;
import java.time.LocalDate;

public class SecurityManager implements Serializable {
    String id, name, password, phone, type="Security Manager";
    LocalDate dob, doj;

    public SecurityManager(String id, String name, String password, String phone, LocalDate dob) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.phone = phone;
        this.dob = dob;
        this.doj = LocalDate.now();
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getDoj() {
        return doj;
    }

    public void setDoj(LocalDate doj) {
        this.doj = doj;
    }

    @Override
    public String toString() {
        return  "ID=" + id + '\n' +
                "Name=" + name + '\n' +
                "Phone=" + phone + '\n' +
                "Type=" + type + '\n' +
                "DoB=" + dob + '\n' +
                "DoJ=" + doj ;
    }
}
