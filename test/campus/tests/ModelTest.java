
package campus.tests;

import campus.Incident;
import campus.Responder;
import campus.Resource;

public class ModelTest {

    public static void main(String[] args) {

        // Test 1: Incident
        Incident incident = new Incident(
            1001, "Fire at Gym", 1, "Gym"
        );

        check(incident.getId() == 1001,
                "Incident ID test failed");

        check(incident.getSeverity() == 1,
                "Incident severity test failed");

        System.out.println("Test 1 passed: Incident");

        // Test 2: Responder
        Responder responder = new Responder(
            101, "Juan Dela Cruz", "FIRE", "Security Office"
        );

        check(responder.isAvailable(),
                "Responder should be available");

        responder.setAvailable(false);

        check(!responder.isAvailable(),
                "Responder availability test failed");

        responder.setLocation("Gym");

        check(responder.getLocation().equals("Gym"),
                "Responder location test failed");

        System.out.println("Test 2 passed: Responder");

        // Test 3: Resource reservation
        Resource resource = new Resource(
            201, "Fire Extinguisher", 10
        );

        check(resource.reserve(2),
                "Reserve test failed");

        check(resource.getAvailableQuantity() == 8,
                "Wrong remaining quantity");

        System.out.println("Test 3 passed: Reserve resources");

        // Test 4: Resource release
        check(resource.release(1),
                "Release test failed");

        check(resource.getAvailableQuantity() == 9,
                "Wrong quantity after release");

        System.out.println("Test 4 passed: Release resources");

        // Test 5: Invalid reservation
        check(!resource.reserve(20),
                "Should not reserve more than available");

        check(!resource.reserve(0),
                "Should not reserve zero resources");

        check(resource.getAvailableQuantity() == 9,
                "Invalid reservation changed quantity");

        System.out.println("Test 5 passed: Invalid reservation");

        // Test 6: Invalid release
        check(!resource.release(5),
                "Should not release more than reserved");

        check(!resource.release(-1),
                "Should not release negative quantity");

        System.out.println("Test 6 passed: Invalid release");

        // Test 7: Negative starting quantity
        boolean errorCaught = false;

        try {
            new Resource(202, "First Aid Kit", -5);
        } catch (IllegalArgumentException e) {
            errorCaught = true;
        }

        check(errorCaught,
                "Negative quantity should be rejected");

        System.out.println("Test 7 passed: Negative quantity");

        System.out.println("\nAll Model tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
