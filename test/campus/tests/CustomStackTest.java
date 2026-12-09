package campus.tests;

import campus.CustomStack;

public class CustomStackTest {

    public static void main(String[] args) {
        CustomStack stack = new CustomStack();

        check(stack.isEmpty(), "New stack should be empty");

        stack.push("First");
        stack.push("Second");

        check(stack.size() == 2, "Stack size should be 2");
        check("Second".equals(stack.peek()), "Peek should return Second");
        check("Second".equals(stack.pop()), "Pop should return Second");
        check("First".equals(stack.pop()), "Pop should return First");
        check(stack.isEmpty(), "Stack should be empty after popping");

        // Test automatic resizing beyond the initial 10 slots
        for (int i = 0; i < 15; i++) {
            stack.push("Action " + i);
        }

        check(stack.size() == 15, "Stack should grow beyond 10 items");
        check("Action 14".equals(stack.pop()), "Last action should come first");

        System.out.println("All CustomStack tests passed!");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
