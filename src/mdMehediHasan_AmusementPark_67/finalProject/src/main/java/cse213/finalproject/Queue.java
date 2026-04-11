package cse213.finalproject;

public class Queue {
    private String QueueId;
    private String QueueLength;
    private String estimatedTime;

    public String getQueueId() {
        return QueueId;
    }

    public void setQueueId(String queueId) {
        QueueId = queueId;
    }

    public String getQueueLength() {
        return QueueLength;
    }

    public void setQueueLength(String queueLength) {
        QueueLength = queueLength;
    }

    public String getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(String estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    @Override
    public String toString() {
        return "Queue{" +
                "QueueId='" + QueueId + '\'' +
                ", QueueLength='" + QueueLength + '\'' +
                ", estimatedTime='" + estimatedTime + '\'' +
                '}';
    }
}
