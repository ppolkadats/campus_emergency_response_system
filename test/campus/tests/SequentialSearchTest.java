package campus.tests;

import campus.Incident;
import campus.SequentialSearch;
import java.util.ArrayList;

public class SequentialSearchTest {

    public static void main(String[] args) {

        ArrayList<Incident> incidents = new ArrayList<>();

        incidents.add(new Incident(1001, "Fire", 1, "Gym"));
        incidents.add(new Incident(1002, "Injury", 2, "Clinic"));
        incidents.add(new Incident(1003, "Water Leak", 3, "Library"));

        // Search for an existing incident
        Incident result = SequentialSearch.searchById(incidents, 1002);

        check(result != null, "Incident 1002 should be found");
        check(result.getId() == 1002, "Incorrect incident found");

        // Search for a missing incident
        Incident missing = SequentialSearch.searchById(incidents, 9999);
        check(missing == null, "Missing incident should return null");

        // Search an empty list
        ArrayList<Incident> emptyList = new ArrayList<>();
        check(SequentialSearch.searchById(emptyList, 1001) == null,
                "Empty list should return null");

        System.out.println("All Sequential Search tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
