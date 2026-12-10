package campus;

public class CustomLinkedList {
    
   // Each node stores one timeline event
    private static class Node {
        String event;
        Node next;

        Node(String event) {
            this.event = event;
            this.next = null;
        }
    }

        private Node head;
        private Node tail;
        private int size;

        public void add(String event) {
            Node newNode = new Node(event);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
            size++;
        }

        public int size() {
            return size;
        }  

        public boolean isEmpty() {
            return head == null;
        }


    // Displays events from oldest to newest
    public void displayTimeline() {
        if (isEmpty()) {
            System.out.println("No timeline events yet.");
            return;
        }
            
        Node current = head;
        int number = 1;

        while (current != null) {
            System.out.println(number + ". " + current.event);
            current = current.next;
            number++;
        }

    }

}
