package campus;

import java.util.NoSuchElementException;

/**
 * Custom FIFO Queue for incoming campus emergency incidents.
 * Built from scratch using linked nodes (no Java built-in Queue/LinkedList).
 */
public class IncidentQueue {

    private static class Node {
        Incident data;
        Node next;

        Node(Incident data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public IncidentQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /**
     * Adds a new incident to the back of the queue.
     * Time: O(1) | Auxiliary Space: O(1)
     */
    public void enqueue(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Cannot enqueue a null incident.");
        }

        Node newNode = new Node(incident);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /**
     * Removes and returns the incident at the front of the queue.
     * Time: O(1) | Auxiliary Space: O(1)
     */
    public Incident dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Incident queue is empty.");
        }

        Incident removed = front.data;
        front = front.next;
        size--;

        if (front == null) {
            rear = null;
        }
        return removed;
    }

    /**
     * Returns the front incident without removing it.
     * Time: O(1) | Auxiliary Space: O(1)
     */
    public Incident peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Incident queue is empty.");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    /**
     * Returns a snapshot array of queued incidents in FIFO order.
     * Time: O(n) | Auxiliary Space: O(n)
     */
    public Incident[] toArray() {
        Incident[] result = new Incident[size];
        Node current = front;
        int index = 0;
        while (current != null) {
            result[index++] = current.data;
            current = current.next;
        }
        return result;
    }
}