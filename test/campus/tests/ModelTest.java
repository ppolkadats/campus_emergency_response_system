package campus.tests;
    
import campus.Incident;
import campus.Responder;
import campus.Resource;

public class ModelTest {

    public static void main(String[] args) {

        Incident incident = new Incident(1001, "Fire at Gym", 1, "Gym");

        Responder responder = new Responder(101, "Juan Dela Cruz", "FIRE", "Security Office");

        Resource resource = new Resource(1, "Fire Extinguisher", 10);

        System.out.println("Incident: " + incident.getDescription());
        System.out.println("Severity: " + incident.getSeverity());
        System.out.println("Status: " + incident.getStatus());

        System.out.println("Responder: " + responder.getName());
        System.out.println("Available: " + responder.isAvailable());

        System.out.println("Resource: " + resource.getName());
        System.out.println("Quantity: " + resource.getAvailableQuantity());

        System.out.println("Reserve 2: " + resource.reserve(2));
        System.out.println("Remaining: " + resource.getAvailableQuantity());
    }
}


