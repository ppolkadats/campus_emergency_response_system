package campus;

import java.util.NoSuchElementException;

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
