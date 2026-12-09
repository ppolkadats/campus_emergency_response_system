package campus;

public class CustomStack {
    
    private String[] actions = new String[10];
    
    private int top = -1;

    public void push(String action) {
        if (top == actions.length - 1) {
            String[] bigger = new String[actions.length * 2];

            for (int i = 0; i < actions.length; i++) {
                bigger[i] = actions[i];
            }

            actions = bigger;
        }

        top++;
        actions[top] = action;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }

        String action = actions[top];
        actions[top] = null;
        top--;

        return action;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return actions[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    public void displayHistory() {
        if (isEmpty()) {
            System.out.println("No actions recorded yet.");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.println(actions[i]);
        }
    }
}