package campus;

public class IncidentBST {

    // Box that holds one incident and points to left and right branches
    private static class Node {
        Incident data;
        Node left;
        Node right;

        // Constructor - creates a new node with an incident
        Node(Incident data) {
            this.data = data;
        }
    }

    // Tracks the top of the tree and total number of incidents
    private Node root;
    private int size;

    // Constructor - starts with an empty tree
    public IncidentBST() {
        root = null;
        size = 0;
    }

    // Adds a new incident to the tree sorted by ID
    public void insert(Incident incident) {
        // Check if the incident is null
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        int newId = incident.getId();

        // If the tree is empty, put it at the very top (root)
        if (root == null) {
            root = new Node(incident);
            size++;
            return;
        }

        Node current = root;
        while (true) {
            int currentId = current.data.getId();

            // Check if the ID already exists
            if (newId == currentId) {
                throw new IllegalArgumentException("Duplicate incident ID: " + newId);
            } else if (newId < currentId) {
                // Smaller ID goes to the left
                if (current.left == null) {
                    current.left = new Node(incident);
                    size++;
                    return;
                }
                current = current.left;
            } else {
                // Bigger ID goes to the right
                if (current.right == null) {
                    current.right = new Node(incident);
                    size++;
                    return;
                }
                current = current.right;
            }
        }
    }

    // Finds and returns an incident by its ID (returns null if not found)
    public Incident search(int id) {
        Node current = root;
        while (current != null) {
            int currentId = current.data.getId();
            if (id == currentId) {
                return current.data;
            } else if (id < currentId) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    // Checks if an incident ID exists in the tree
    public boolean contains(int id) {
        return search(id) != null;
    }

    // Removes an incident from the tree by its ID
    public boolean delete(int id) {
        // Stop if the ID is not in the tree
        if (!contains(id)) {
            return false;
        }
        root = removeNode(root, id);
        size--;
        return true;
    }

    // Helper method to find and remove the matching node
    private Node removeNode(Node current, int id) {
        if (current == null) {
            return null;
        }

        int currentId = current.data.getId();
        if (id < currentId) {
            current.left = removeNode(current.left, id);
        } else if (id > currentId) {
            current.right = removeNode(current.right, id);
        } else {
            // Node has 0 or 1 child
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            // Node has 2 children - replace with smallest ID on the right side
            Node smallest = findSmallest(current.right);
            current.data = smallest.data;
            current.right = removeNode(current.right, smallest.data.getId());
        }
        return current;
    }

    // Finds the leftmost (smallest ID) node
    private Node findSmallest(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // Returns all incidents in order from smallest ID to largest ID
    public Incident[] inOrderToArray() {
        Incident[] list = new Incident[size];
        int[] index = new int[1];
        fillInOrder(root, list, index);
        return list;
    }

    // Helper method to visit left, current, then right nodes in order
    private void fillInOrder(Node node, Incident[] list, int[] index) {
        if (node == null) {
            return;
        }
        fillInOrder(node.left, list, index);
        list[index[0]] = node.data;
        index[0]++;
        fillInOrder(node.right, list, index);
    }

    // Checks if the tree has no incidents
    public boolean isEmpty() {
        return size == 0;
    }

    // Returns how many incidents are in the tree
    public int size() {
        return size;
    }
}