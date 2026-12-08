package campus.tests;

import campus.Incident;
import campus.IncidentQueue;
import java.util.NoSuchElementException;

public class IncidentQueueTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== Running IncidentQueue Tests ===");

        testNormalFifoOrder();
        testBoundarySingleItemAndReuse();
        testInvalidEmptyOperations();
        testInvalidNullEnqueue();

        System.out.println("===================================");
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }

    // 1. NORMAL CASE: First-In, First-Out order
    private static void testNormalFifoOrder() {
        IncidentQueue queue = new IncidentQueue();
        Incident i1 = new Incident(101, "Fire alarm", 5, "Library");
        Incident i2 = new Incident(102, "Fainted student", 4, "Gym");
        Incident i3 = new Incident(103, "Broken lock", 2, "Lab 2");

        queue.enqueue(i1);
        queue.enqueue(i2);
        queue.enqueue(i3);

        check(queue.size() == 3, "Normal: size should be 3");
        check(queue.peek().getId() == 101, "Normal: peek should return first incident (101)");
        check(queue.dequeue().getId() == 101, "Normal: 1st dequeue should be 101");
        check(queue.dequeue().getId() == 102, "Normal: 2nd dequeue should be 102");
        check(queue.dequeue().getId() == 103, "Normal: 3rd dequeue should be 103");
        check(queue.isEmpty(), "Normal: queue should be empty after all dequeues");
    }

    // 2. BOUNDARY CASE: Single item, empty, then enqueue again
    private static void testBoundarySingleItemAndReuse() {
        IncidentQueue queue = new IncidentQueue();
        check(queue.isEmpty() && queue.size() == 0, "Boundary: new queue starts empty");

        Incident only = new Incident(201, "Power outage", 3, "Admin");
        queue.enqueue(only);
        check(queue.size() == 1, "Boundary: size is 1 after single enqueue");
        check(queue.dequeue().getId() == 201, "Boundary: dequeue returns single item");
        check(queue.isEmpty(), "Boundary: queue is empty again");

        // Reuse after emptying
        Incident next = new Incident(202, "Water leak", 2, "Canteen");
        queue.enqueue(next);
        check(queue.peek().getId() == 202 && queue.size() == 1, "Boundary: queue works after being emptied");
    }

    // 3. INVALID CASE: Dequeue and peek on an empty queue
    private static void testInvalidEmptyOperations() {
        IncidentQueue queue = new IncidentQueue();

        boolean dequeueThrew = false;
        try {
            queue.dequeue();
        } catch (NoSuchElementException e) {
            dequeueThrew = true;
        }
        check(dequeueThrew, "Invalid: dequeue on empty queue throws NoSuchElementException");

        boolean peekThrew = false;
        try {
            queue.peek();
        } catch (NoSuchElementException e) {
            peekThrew = true;
        }
        check(peekThrew, "Invalid: peek on empty queue throws NoSuchElementException");
    }

    // 4. INVALID CASE: Enqueue null
    private static void testInvalidNullEnqueue() {
        IncidentQueue queue = new IncidentQueue();

        boolean nullThrew = false;
        try {
            queue.enqueue(null);
        } catch (IllegalArgumentException e) {
            nullThrew = true;
        }
        check(nullThrew, "Invalid: enqueue(null) throws IllegalArgumentException");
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