
package campus.tests;

import campus.CustomLinkedList;

public class CustomLinkedListTest {

    public static void main(String[] args) {

        CustomLinkedList timeline = new CustomLinkedList();

        // Check if the list starts empty
        check(timeline.isEmpty(), "List should start empty");
        check(timeline.size() == 0, "Size should start at zero");

        // Add some incident events
        timeline.add("Incident Reported");
        timeline.add("Incident Priority");
        timeline.add("Responder Dispatched");

        check(!timeline.isEmpty(), "List should not be empty");
        check(timeline.size() == 3, "Size should be 3");

        System.out.println("===== INCIDENT TIMELINE =====");
        timeline.displayTimeline();

        System.out.println("All linked list tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Test failed: " + message);
        }
    }
}
