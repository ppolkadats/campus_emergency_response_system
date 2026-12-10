package campus.tests;

import campus.Incident;
import campus.IncidentHeap;
import java.util.NoSuchElementException;

public class IncidentHeapTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Running IncidentHeap Tests ===");

        testNormalPriorityOrder();
        testBoundarySingleItemAndReuse();
        testInvalidEmptyOperations();
        testInvalidNullInsert();

        System.out.println("==================================");
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }

    private static void testNormalPriorityOrder() {
        IncidentHeap heap = new IncidentHeap();
        Incident i1 = new Incident(101, "Broken window", 2, "Library");
        Incident i2 = new Incident(102, "Chemical spill", 5, "Science Lab");
        Incident i3 = new Incident(103, "Sprained ankle", 3, "Gym");
        Incident i4 = new Incident(104, "Gas leak", 5, "Canteen");

        heap.insert(i1);
        heap.insert(i2);
        heap.insert(i3);
        heap.insert(i4);

        check(heap.size() == 4, "Normal: size should be 4");
        check(heap.peek().getId() == 102, "Normal: peek should return ID 102 (severity 5, lower ID)");
        check(heap.extractMax().getId() == 102, "Normal: 1st extract should be 102");
        check(heap.extractMax().getId() == 104, "Normal: 2nd extract should be 104 (severity 5 tie-breaker)");
        check(heap.extractMax().getId() == 103, "Normal: 3rd extract should be 103 (severity 3)");
        check(heap.extractMax().getId() == 101, "Normal: 4th extract should be 101 (severity 2)");
        check(heap.isEmpty(), "Normal: heap should be empty after all extracts");
    }

    private static void testBoundarySingleItemAndReuse() {
        IncidentHeap heap = new IncidentHeap();
        check(heap.isEmpty() && heap.size() == 0, "Boundary: new heap starts empty");

        Incident only = new Incident(201, "Power outage", 4, "Admin");
        heap.insert(only);
        check(heap.size() == 1, "Boundary: size is 1 after single insert");
        check(heap.extractMax().getId() == 201, "Boundary: extract returns single item");
        check(heap.isEmpty(), "Boundary: heap is empty again");

        Incident next = new Incident(202, "Water leak", 1, "Gate 1");
        heap.insert(next);
        check(heap.peek().getId() == 202 && heap.size() == 1, "Boundary: heap works after being emptied");
    }

    private static void testInvalidEmptyOperations() {
        IncidentHeap heap = new IncidentHeap();

        boolean extractThrew = false;
        try {
            heap.extractMax();
        } catch (NoSuchElementException e) {
            extractThrew = true;
        }
        check(extractThrew, "Invalid: extractMax on empty heap throws NoSuchElementException");

        boolean peekThrew = false;
        try {
            heap.peek();
        } catch (NoSuchElementException e) {
            peekThrew = true;
        }
        check(peekThrew, "Invalid: peek on empty heap throws NoSuchElementException");
    }

    private static void testInvalidNullInsert() {
        IncidentHeap heap = new IncidentHeap();

        boolean nullThrew = false;
        try {
            heap.insert(null);
        } catch (IllegalArgumentException e) {
            nullThrew = true;
        }
        check(nullThrew, "Invalid: insert(null) throws IllegalArgumentException");
    }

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