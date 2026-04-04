package com.example.projectfile.Akash;

import java.io.Serializable;
import java.time.LocalDate;

public class SecurityReport implements Serializable {
    String reportID, reportedID, subjectID, type, description, status;
    LocalDate timestamp;

    public SecurityReport(String reportID, String reportedID, String subjectID, String type, String description) {
        this.reportID = reportID;
        this.reportedID = reportedID;
        this.subjectID = subjectID;
        this.type = type;
        this.description = description;
        this.status = "pending";
        this.timestamp = LocalDate.now();
    }

    public String getReportID() {
        return reportID;
    }

    public void setReportID(String reportID) {
        this.reportID = reportID;
    }

    public String getReportedID() {
        return reportedID;
    }

    public void setReportedID(String reportedID) {
        this.reportedID = reportedID;
    }

    public String getSubjectID() {
        return subjectID;
    }

    public void setSubjectID(String subjectID) {
        this.subjectID = subjectID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDate timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "SecurityReport{" +
                "reportID='" + reportID + '\'' +
                ", reportedID='" + reportedID + '\'' +
                ", subjectID='" + subjectID + '\'' +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}