package campus.tests;

import campus.SelectionSort;
import campus.Incident;
import java.util.ArrayList;

public class SelectionSortTest {

    public static void main(String[] args) {

        ArrayList<Incident> incidents = new ArrayList<>();

        incidents.add(new Incident(1001, "Broken window", 4, "Room 101"));
        incidents.add(new Incident(1002, "Fire", 1, "Gym"));
        incidents.add(new Incident(1003, "Water leak", 3, "Library"));
        incidents.add(new Incident(1004, "Injury", 2, "Clinic"));

        SelectionSort.sortBySeverity(incidents);

        check(incidents.get(0).getId() == 1002, "Critical first");
        check(incidents.get(1).getId() == 1004, "High second");
        check(incidents.get(2).getId() == 1003, "Medium third");
        check(incidents.get(3).getId() == 1001, "Low last");

        System.out.println("===== SELECTION SORT RESULT =====");

        for (Incident incident : incidents) {
            System.out.println(
                "ID: " + incident.getId()
                + " | Severity: " + incident.getSeverity()
            );
        }

        System.out.println("All Selection Sort tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
