package campus;

import java.util.NoSuchElementException;

public class IncidentManager {

    private IncidentQueue incomingQueue;
    private IncidentHeap priorityHeap;
    private IncidentBST incidentTree;

    // Sets up the queue, heap, and search tree
    public IncidentManager() {
        incomingQueue = new IncidentQueue();
        priorityHeap = new IncidentHeap();
        incidentTree = new IncidentBST();
    }

    // Reports a new incident, blocks duplicate IDs, and adds it to the BST and Queue
    public void reportIncident(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        // Make sure severity stays in the team's 1 to 4 range
        if (incident.getSeverity() < 1 || incident.getSeverity() > 4) {
            throw new IllegalArgumentException("Severity must be between 1 and 4.");
        }

        // Block duplicate IDs using the BST
        if (incidentTree.search(incident.getId()) != null) {
            throw new IllegalArgumentException("Incident ID already exists: " + incident.getId());
        }

        incident.setStatus("REPORTED");
        incidentTree.insert(incident);
        incomingQueue.enqueue(incident);
    }

    // Moves the next incoming incident from the Queue into the Priority Heap
    public Incident prioritizeNextIncident() {
        if (incomingQueue.isEmpty()) {
            throw new NoSuchElementException("No incoming incidents to prioritize.");
        }

        Incident next = incomingQueue.dequeue();
        priorityHeap.insert(next);
        return next;
    }

    // Moves all waiting incidents from the Queue into the Priority Heap
    public int prioritizeAllIncoming() {
        int movedCount = 0;
        while (!incomingQueue.isEmpty()) {
            prioritizeNextIncident();
            movedCount++;
        }
        return movedCount;
    }

    // Pulls the most urgent incident from the Heap and assigns an available responder
    public Incident dispatchNextIncident(Responder responder) {
        if (responder == null) {
            throw new IllegalArgumentException("Responder cannot be null.");
        }

        // Check if the responder is free before dispatching
        if (!responder.isAvailable()) {
            throw new IllegalStateException("Responder is currently busy.");
        }

        if (priorityHeap.isEmpty()) {
            throw new NoSuchElementException("No prioritized incidents waiting for dispatch.");
        }

        Incident urgent = priorityHeap.extractMax();
        urgent.setStatus("DISPATCHED");
        responder.setAvailable(false);
        return urgent;
    }

    // Marks a dispatched incident as resolved and frees the responder
    public Incident resolveIncident(int incidentId, Responder responder) {
        Incident incident = incidentTree.search(incidentId);

        if (incident == null) {
            throw new NoSuchElementException("Incident not found: " + incidentId);
        }

        // Only dispatched incidents can be marked resolved
        if (!"DISPATCHED".equals(incident.getStatus())) {
            throw new IllegalStateException("Incident must be DISPATCHED before it can be resolved.");
        }

        incident.setStatus("RESOLVED");

        if (responder != null) {
            responder.setAvailable(true);
        }

        return incident;
    }

    // Finds any reported incident by its ID using the BST
    public Incident findIncidentById(int incidentId) {
        return incidentTree.search(incidentId);
    }

    // Returns how many incidents are waiting in the incoming Queue
    public int getIncomingCount() {
        return incomingQueue.size();
    }

    // Returns how many incidents are waiting in the Priority Heap
    public int getWaitingCount() {
        return priorityHeap.size();
    }

    public IncidentQueue getIncomingQueue() {
        return incomingQueue;
    }

    public IncidentHeap getPriorityHeap() {
        return priorityHeap;
    }

    public IncidentBST getIncidentTree() {
        return incidentTree;
    }
}