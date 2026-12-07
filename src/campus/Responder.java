package campus;

public class Responder {

    private int id;
    private String name;
    private String specialization;
    private String location;
    private boolean available;

    public Responder(int id, String name, String specialization,
                     String location, boolean available) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.location = location;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getLocation() {
        return location;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
