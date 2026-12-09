package campus.tests;

import campus.Incident;
import campus.BubbleSort;
import campus.SelectionSort;
import campus.SequentialSearch;
import java.util.ArrayList;

public class SortingEdgeCaseTest {

    public static void main(String[] args) {

        // Test 1: Sort an empty list
        ArrayList<Incident> empty = new ArrayList<>();

        BubbleSort.sortBySeverity(empty);
        SelectionSort.sortBySeverity(empty);

        check(empty.isEmpty(), "Empty list test failed");
        System.out.println("Test 1 passed: Empty list");

        // Test 2: Sort one incident
        ArrayList<Incident> one = new ArrayList<>();
        one.add(new Incident(1001, "Fire", 1, "Gym"));

        BubbleSort.sortBySeverity(one);
        SelectionSort.sortBySeverity(one);

        check(one.size() == 1, "Single incident test failed");
        check(one.get(0).getId() == 1001, "Wrong incident");
        System.out.println("Test 2 passed: One incident");

        // Test 3: Sort incidents with the same severity
        ArrayList<Incident> same = new ArrayList<>();

        same.add(new Incident(1003, "Injury", 2, "Clinic"));
        same.add(new Incident(1001, "Fire", 2, "Gym"));
        same.add(new Incident(1002, "Flood", 2, "Library"));

        ArrayList<Incident> bubbleList = new ArrayList<>(same);
        ArrayList<Incident> selectionList = new ArrayList<>(same);

        BubbleSort.sortBySeverity(bubbleList);
        SelectionSort.sortBySeverity(selectionList);

        check(bubbleList.size() == 3, "Bubble Sort lost records");
        check(selectionList.size() == 3, "Selection Sort lost records");

        for (Incident incident : bubbleList) {
            check(incident.getSeverity() == 2, "Bubble Sort test failed");
        }

        for (Incident incident : selectionList) {
            check(incident.getSeverity() == 2, "Selection Sort test failed");
        }

        System.out.println("Test 3 passed: Same severity");

        // Test 4: Search for a missing incident
        Incident missing = SequentialSearch.searchById(same, 9999);

        check(missing == null, "Missing incident test failed");
        System.out.println("Test 4 passed: Missing incident");

        // Test 5: Search an empty list
        Incident result = SequentialSearch.searchById(empty, 1001);

        check(result == null, "Empty search test failed");
        System.out.println("Test 5 passed: Empty search");

        System.out.println("\nAll edge case tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
