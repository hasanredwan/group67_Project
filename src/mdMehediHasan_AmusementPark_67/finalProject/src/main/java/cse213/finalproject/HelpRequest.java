package cse213.finalproject;

public class HelpRequest {
    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    private String requestId;
    private String issueDate;
    private String status;
    private String response;

    @Override
    public String toString() {
        return "HelpRequest{" +
                "requestId='" + requestId + '\'' +
                ", issueDate='" + issueDate + '\'' +
                ", status='" + status + '\'' +
                ", response='" + response + '\'' +
                '}';
    }
}
