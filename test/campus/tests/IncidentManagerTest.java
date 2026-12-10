package campus.tests;

import campus.Incident;
import campus.IncidentManager;
import campus.Responder;
import java.util.NoSuchElementException;

public class IncidentManagerTest {

    // Counters to track how many checks pass or fail
    private static int passed = 0;
    private static int failed = 0;

    // Main method - runs all IncidentManager tests
    public static void main(String[] args) {
        System.out.println("=== Running IncidentManager Tests ===");

        testNormalWorkflow();
        testBoundaryCases();
        testInvalidCases();

        System.out.println("=====================================");
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }

    // 1. NORMAL CASE: Report, prioritize, dispatch urgent first, and resolve
    private static void testNormalWorkflow() {
        IncidentManager manager = new IncidentManager();
        Responder r1 = new Responder(1, "Officer Cruz", "Safety", "Main Gate");

        // Report 3 incidents with severities in the 1 to 4 range
        manager.reportIncident(new Incident(101, "Power outage", 3, "Admin"));
        manager.reportIncident(new Incident(102, "Gas leak", 1, "Science Lab"));
        manager.reportIncident(new Incident(103, "Fainted student", 2, "Gym"));

        check(manager.getIncomingCount() == 3, "Normal: 3 incidents waiting in incoming queue");
        check(manager.findIncidentById(102) != null && manager.findIncidentById(102).getStatus().equals("REPORTED"),
                "Normal: reported incident is saved in BST with REPORTED status");

        // Move all incoming incidents to the priority heap
        int moved = manager.prioritizeAllIncoming();
        check(moved == 3 && manager.getIncomingCount() == 0 && manager.getWaitingCount() == 3,
                "Normal: all 3 incidents moved from queue to heap");

        // Dispatch the most urgent incident (severity 1 -> ID 102)
        Incident dispatched = manager.dispatchNextIncident(r1);
        check(dispatched.getId() == 102, "Normal: dispatch picks severity 1 incident (ID 102) first");
        check(dispatched.getStatus().equals("DISPATCHED") && !r1.isAvailable(),
                "Normal: incident becomes DISPATCHED and responder becomes busy");
        check(manager.getWaitingCount() == 2, "Normal: heap now has 2 waiting incidents left");

        // Resolve the dispatched incident and free the responder
        Incident resolved = manager.resolveIncident(102, r1);
        check(resolved.getStatus().equals("RESOLVED") && r1.isAvailable(),
                "Normal: incident becomes RESOLVED and responder is available again");
    }

    // 2. BOUNDARY CASE: Empty manager and single-incident lifecycle
    private static void testBoundaryCases() {
        IncidentManager manager = new IncidentManager();
        Responder r1 = new Responder(2, "Nurse Reyes", "Medical", "Clinic");

        check(manager.getIncomingCount() == 0 && manager.getWaitingCount() == 0,
                "Boundary: new manager starts empty");
        check(manager.prioritizeAllIncoming() == 0,
                "Boundary: prioritizing empty queue moves 0 items");

        // Run a single incident through the full lifecycle
        manager.reportIncident(new Incident(201, "Minor scratch", 4, "Library"));
        Incident moved = manager.prioritizeNextIncident();
        check(moved.getId() == 201 && manager.getWaitingCount() == 1,
                "Boundary: single incident moves to heap");

        Incident dispatched = manager.dispatchNextIncident(r1);
        Incident resolved = manager.resolveIncident(201, r1);
        check(dispatched.getId() == 201 && resolved.getStatus().equals("RESOLVED") && r1.isAvailable(),
                "Boundary: single incident completes full report-to-resolve flow");
    }

    // 3. INVALID CASE: Null input, bad severity, duplicate ID, empty ops, busy responder
    private static void testInvalidCases() {
        IncidentManager manager = new IncidentManager();
        Responder r1 = new Responder(3, "Officer Lim", "Security", "Gate 2");

        // Block null incident
        boolean nullThrew = false;
        try {
            manager.reportIncident(null);
        } catch (IllegalArgumentException e) {
            nullThrew = true;
        }
        check(nullThrew, "Invalid: reportIncident(null) throws IllegalArgumentException");

        // Block severity outside 1 to 4
        boolean badSeverityThrew = false;
        try {
            manager.reportIncident(new Incident(300, "Test error", 5, "Canteen"));
        } catch (IllegalArgumentException e) {
            badSeverityThrew = true;
        }
        check(badSeverityThrew, "Invalid: severity 5 throws IllegalArgumentException");

        // Block prioritizing when queue is empty
        boolean emptyPrioritizeThrew = false;
        try {
            manager.prioritizeNextIncident();
        } catch (NoSuchElementException e) {
            emptyPrioritizeThrew = true;
        }
        check(emptyPrioritizeThrew, "Invalid: prioritizeNextIncident on empty queue throws NoSuchElementException");

        // Block dispatching when heap is empty
        boolean emptyDispatchThrew = false;
        try {
            manager.dispatchNextIncident(r1);
        } catch (NoSuchElementException e) {
            emptyDispatchThrew = true;
        }
        check(emptyDispatchThrew, "Invalid: dispatchNextIncident on empty heap throws NoSuchElementException");

        // Add one valid incident to test duplicate ID and invalid resolve checks
        manager.reportIncident(new Incident(301, "Broken lock", 3, "Lab 2"));

        // Block duplicate ID
        boolean duplicateThrew = false;
        try {
            manager.reportIncident(new Incident(301, "Water leak", 2, "Hallway"));
        } catch (IllegalArgumentException e) {
            duplicateThrew = true;
        }
        check(duplicateThrew, "Invalid: duplicate ID throws IllegalArgumentException");

        // Block resolving an incident that has not been dispatched yet
        boolean notDispatchedThrew = false;
        try {
            manager.resolveIncident(301, r1);
        } catch (IllegalStateException e) {
            notDispatchedThrew = true;
        }
        check(notDispatchedThrew, "Invalid: resolving a REPORTED incident throws IllegalStateException");

        // Block resolving an ID that does not exist
        boolean missingResolveThrew = false;
        try {
            manager.resolveIncident(999, r1);
        } catch (NoSuchElementException e) {
            missingResolveThrew = true;
        }
        check(missingResolveThrew, "Invalid: resolving missing ID throws NoSuchElementException");

        // Block dispatching to a busy responder
        manager.prioritizeNextIncident();
        r1.setAvailable(false);
        boolean busyResponderThrew = false;
        try {
            manager.dispatchNextIncident(r1);
        } catch (IllegalStateException e) {
            busyResponderThrew = true;
        }
        check(busyResponderThrew, "Invalid: dispatching to busy responder throws IllegalStateException");
    }

    // Helper method to print PASS or FAIL for each check
    private static void check(boolean condition, String testName) {
        if (condition) {
            System.out.println("[PASS] " + testName);
            passed++;
        } else {
            System.out.println("[FAIL] " + testName);
            failed++;
        }
    }
}