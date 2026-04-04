package com.example.projectfile.Akash;

import java.io.Serializable;
import java.time.LocalDate;

public class RulesRegulations implements Serializable {
    String title, description;
    LocalDate createdAt;

    public RulesRegulations(String title, String description) {
        this.title = title;
        this.description = description;
        this.createdAt = LocalDate.now();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return  "Title: " + title +
                " (" + createdAt + ")" + "\n" +
                "Description:" + "\n" + description + "\n";
    }
}
