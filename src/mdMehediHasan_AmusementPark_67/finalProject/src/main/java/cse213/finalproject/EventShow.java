package cse213.finalproject;

public class EventShow {
    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    private String eventId;
    private  String eventName;
    private String schedule;
    private String venue;
    private String capacity;

    @Override
    public String toString() {
        return "EventShow{" +
                "eventId='" + eventId + '\'' +
                ", eventName='" + eventName + '\'' +
                ", schedule='" + schedule + '\'' +
                ", venue='" + venue + '\'' +
                ", capacity='" + capacity + '\'' +
                '}';
    }
}
