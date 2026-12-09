package campus;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class IncidentHeapTest {

    private ArrayList<Incident> heap;

    public IncidentHeap() {
        heap = new ArrayList<>();
    }

    public void insert(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }
        heap.add(incident);
        moveUp(heap.size() - 1);
    }

    public Incident extractMax() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        Incident top = heap.get(0);
        Incident last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            moveDown(0);
        }

        return top;
    }

    public Incident peek() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public Incident[] toArray() {
        Incident[] list = new Incident[heap.size()];
        for (int i = 0; i < heap.size(); i++) {
            list[i] = heap.get(i);
        }
        return list;
    }

    private void moveUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (isMoreUrgent(heap.get(index), heap.get(parentIndex))) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void moveDown(int index) {
        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int biggest = index;

            if (leftChild < heap.size() && isMoreUrgent(heap.get(leftChild), heap.get(biggest))) {
                biggest = leftChild;
            }
            if (rightChild < heap.size() && isMoreUrgent(heap.get(rightChild), heap.get(biggest))) {
                biggest = rightChild;
            }

            if (biggest != index) {
                swap(index, biggest);
                index = biggest;
            } else {
                break;
            }
        }
    }

    private boolean isMoreUrgent(Incident a, Incident b) {
        if (a.getSeverity() != b.getSeverity()) {
            return a.getSeverity() > b.getSeverity();
        }
        return a.getId() < b.getId();
    }

    private void swap(int i, int j) {
        Incident temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}
