package campus.tests;

import campus.BubbleSort;
import campus.Incident;
import java.util.ArrayList;

public class BubbleSortTest {

    public static void main(String[] args) {

        ArrayList<Incident> incidents = new ArrayList<>();

        incidents.add(new Incident(1001, "Broken window", 4, "Room 101"));
        incidents.add(new Incident(1002, "Fire", 1, "Gym"));
        incidents.add(new Incident(1003, "Injury", 2, "Clinic"));
        incidents.add(new Incident(1004, "Water leak", 3, "Library"));

        BubbleSort.sortBySeverity(incidents);

        // Check the correct order
        check(incidents.get(0).getId() == 1002, "Critical should be first");
        check(incidents.get(1).getId() == 1003, "High should be second");
        check(incidents.get(2).getId() == 1004, "Medium should be third");
        check(incidents.get(3).getId() == 1001, "Low should be last");

        System.out.println("===== SORTED INCIDENTS =====");

        for (Incident incident : incidents) {
            System.out.println("ID: " + incident.getId() + " | Severity: " + incident.getSeverity() + " | " + incident.getDescription());
        }

        System.out.println("All Bubble Sort tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
