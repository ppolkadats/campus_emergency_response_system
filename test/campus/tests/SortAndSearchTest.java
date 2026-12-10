package campus.tests;

import campus.Incident;
import campus.InsertionSort;
import campus.IterativeBinarySearch;

public class SortAndSearchTest {

    // Counters to track how many checks pass or fail
    private static int passed = 0;
    private static int failed = 0;

    // Main method - runs all Insertion Sort and Binary Search tests
    public static void main(String[] args) {
        System.out.println("=== Running Sort and Search Tests ===");

        testNormalSortAndSearch();
        testBoundaryCases();
        testInvalidCases();

        System.out.println("=====================================");
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }

    // 1. NORMAL CASE: Sort a copy by ID and find items with binary search
    private static void testNormalSortAndSearch() {
        Incident[] unsorted = {
            new Incident(105, "Power outage", 3, "Admin"),
            new Incident(101, "Fainted student", 4, "Gym"),
            new Incident(108, "Broken lock", 2, "Lab 2"),
            new Incident(103, "Water leak", 2, "Canteen")
        };

        // Sort into a new array and check that the IDs are in order
        Incident[] sorted = InsertionSort.sortById(unsorted);
        check(sorted.length == 4, "Normal: sorted array has 4 incidents");
        boolean isSorted = sorted[0].getId() == 101
                && sorted[1].getId() == 103
                && sorted[2].getId() == 105
                && sorted[3].getId() == 108;
        check(isSorted, "Normal: InsertionSort orders incidents from smallest to largest ID");

        // Make sure the original unsorted array was not changed
        boolean originalUntouched = unsorted[0].getId() == 105 && unsorted[1].getId() == 101;
        check(originalUntouched, "Normal: original array stays unchanged (sorted a copy)");

        // Search for first, middle, last, and missing IDs in the sorted array
        check(IterativeBinarySearch.searchById(sorted, 101) == 0, "Normal: binary search finds first ID at index 0");
        check(IterativeBinarySearch.searchById(sorted, 105) == 2, "Normal: binary search finds middle ID at index 2");
        check(IterativeBinarySearch.searchById(sorted, 108) == 3, "Normal: binary search finds last ID at index 3");
        check(IterativeBinarySearch.searchById(sorted, 999) == -1, "Normal: binary search returns -1 for missing ID");
    }

    // 2. BOUNDARY CASE: Empty array and single-item array
    private static void testBoundaryCases() {
        Incident[] empty = new Incident[0];
        Incident[] emptySorted = InsertionSort.sortById(empty);
        check(emptySorted.length == 0, "Boundary: sorting empty array returns empty array");
        check(IterativeBinarySearch.searchById(emptySorted, 101) == -1, "Boundary: searching empty array returns -1");

        // Single-item array
        Incident[] single = { new Incident(201, "Gas leak", 1, "Science Lab") };
        Incident[] singleSorted = InsertionSort.sortById(single);
        check(singleSorted.length == 1 && singleSorted[0].getId() == 201, "Boundary: single-item sort works");
        check(IterativeBinarySearch.searchById(singleSorted, 201) == 0, "Boundary: single-item search finds index 0");
        check(IterativeBinarySearch.searchById(singleSorted, 202) == -1, "Boundary: single-item search returns -1 if missing");
    }

    // 3. INVALID CASE: Null arrays and running binary search on unsorted data
    private static void testInvalidCases() {
        // Check if sorting null throws an error
        boolean nullSortThrew = false;
        try {
            InsertionSort.sortById(null);
        } catch (IllegalArgumentException e) {
            nullSortThrew = true;
        }
        check(nullSortThrew, "Invalid: sortById(null) throws IllegalArgumentException");

        // Check if searching null throws an error
        boolean nullSearchThrew = false;
        try {
            IterativeBinarySearch.searchById(null, 101);
        } catch (IllegalArgumentException e) {
            nullSearchThrew = true;
        }
        check(nullSearchThrew, "Invalid: searchById(null) throws IllegalArgumentException");

        // Check if binary search blocks an unsorted array
        Incident[] notSorted = {
            new Incident(305, "Fire alarm", 1, "Library"),
            new Incident(301, "Broken window", 2, "Room 101")
        };
        boolean unsortedSearchThrew = false;
        try {
            IterativeBinarySearch.searchById(notSorted, 301);
        } catch (IllegalArgumentException e) {
            unsortedSearchThrew = true;
        }
        check(unsortedSearchThrew, "Invalid: binary search rejects unsorted array");
    }

    // Helper method to print PASS or FAIL for each test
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