package campus.tests;

import campus.Incident;
import campus.IncidentBST;

public class IncidentBSTTest {

    // Counters to track how many checks pass or fail
    private static int passed = 0;
    private static int failed = 0;

    // Main method - runs all BST tests
    public static void main(String[] args) {
        System.out.println("=== Running IncidentBST Tests ===");

        testNormalOperations();
        testBoundaryCases();
        testInvalidOperations();

        System.out.println("=================================");
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }

    // 1. NORMAL CASE: Insert, search, sorted order, and delete
    private static void testNormalOperations() {
        IncidentBST bst = new IncidentBST();

        // Add incidents out of order by ID
        bst.insert(new Incident(105, "Power outage", 3, "Admin"));
        bst.insert(new Incident(102, "Fire alarm", 1, "Library"));
        bst.insert(new Incident(108, "Broken lock", 2, "Lab 2"));
        bst.insert(new Incident(101, "Fainted student", 4, "Gym"));
        bst.insert(new Incident(103, "Water leak", 2, "Canteen"));

        check(bst.size() == 5, "Normal: size should be 5");
        check(bst.search(102) != null && bst.search(102).getDescription().equals("Fire alarm"), "Normal: search finds ID 102");
        check(bst.contains(108), "Normal: contains returns true for existing ID");
        check(!bst.contains(999), "Normal: contains returns false for missing ID");

        // Check that inOrderToArray sorts IDs from smallest to largest
        Incident[] sorted = bst.inOrderToArray();
        boolean isSorted = sorted.length == 5
                && sorted[0].getId() == 101
                && sorted[1].getId() == 102
                && sorted[2].getId() == 103
                && sorted[3].getId() == 105
                && sorted[4].getId() == 108;
        check(isSorted, "Normal: inOrderToArray returns incidents sorted by ID");

        // Delete an incident and verify it is gone
        check(bst.delete(102), "Normal: delete returns true for existing ID 102");
        check(bst.size() == 4 && bst.search(102) == null, "Normal: ID 102 is removed after delete");
    }

    // 2. BOUNDARY CASE: Empty tree, single item, and reuse after emptying
    private static void testBoundaryCases() {
        IncidentBST bst = new IncidentBST();
        check(bst.isEmpty() && bst.size() == 0, "Boundary: new tree starts empty");
        check(bst.search(101) == null, "Boundary: search on empty tree returns null");
        check(!bst.delete(101), "Boundary: delete on empty tree returns false");

        // Add one item (root) and remove it
        bst.insert(new Incident(201, "Gas leak", 1, "Science Lab"));
        check(bst.size() == 1, "Boundary: size is 1 after single insert");
        check(bst.delete(201) && bst.isEmpty(), "Boundary: deleting root leaves tree empty");

        // Add another item after emptying
        bst.insert(new Incident(202, "Sprained ankle", 3, "Field"));
        check(bst.size() == 1 && bst.contains(202), "Boundary: tree works after being emptied");
    }

    // 3. INVALID CASE: Null incident and duplicate ID
    private static void testInvalidOperations() {
        IncidentBST bst = new IncidentBST();
        bst.insert(new Incident(301, "Broken window", 2, "Room 101"));

        // Check if null insert is blocked
        boolean nullThrew = false;
        try {
            bst.insert(null);
        } catch (IllegalArgumentException e) {
            nullThrew = true;
        }
        check(nullThrew, "Invalid: insert(null) throws IllegalArgumentException");

        // Check if duplicate ID is blocked
        boolean duplicateThrew = false;
        try {
            bst.insert(new Incident(301, "Different emergency", 4, "Clinic"));
        } catch (IllegalArgumentException e) {
            duplicateThrew = true;
        }
        check(duplicateThrew, "Invalid: duplicate ID throws IllegalArgumentException");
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