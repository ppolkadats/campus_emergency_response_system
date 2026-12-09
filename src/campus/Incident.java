package campus;

public class Incident {

    private CustomLinkedList timeline = new CustomLinkedList(); 

  //This stores
    private int id;
    private String description;
    private int severity;
    private String location;
    private String status;

    public Incident(int id, String description,
                    int severity, String location) {
        this.id = id;
        this.description = description;
        this.severity = severity;
        this.location = location;
        this.status = "REPORTED";
    }
   
    public void addTimelineEvent(String event) {
        timeline.add(event);
    }

        public void displayTimeline() {
        System.out.println("===== INCIDENT #" + id + " TIMELINE =====");
        timeline.displayTimeline();
        }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public int getSeverity() {
        return severity;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}