package campus;

public class IterativeBinarySearch {

    // Finds the index of an incident by ID in a sorted array (returns -1 if not found)
    public static int searchById(Incident[] sortedIncidents, int targetId) {
        // Check if the input array is null
        if (sortedIncidents == null) {
            throw new IllegalArgumentException("Incident array cannot be null.");
        }

        // Check if the array is sorted by ID first
        if (!isSortedById(sortedIncidents)) {
            throw new IllegalArgumentException("Array must be sorted by ID before binary search.");
        }

        int low = 0;
        int high = sortedIncidents.length - 1;

        // Keep cutting the search range in half while items remain
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midId = sortedIncidents[mid].getId();

            if (midId == targetId) {
                // Found the matching ID, return its position
                return mid;
            } else if (midId < targetId) {
                // Target ID is bigger, search the right half
                low = mid + 1;
            } else {
                // Target ID is smaller, search the left half
                high = mid - 1;
            }
        }

        // Return -1 if the ID is not in the array
        return -1;
    }

    // Helper method to verify that IDs are sorted from smallest to largest
    private static boolean isSortedById(Incident[] incidents) {
        for (int i = 0; i < incidents.length - 1; i++) {
            if (incidents[i].getId() > incidents[i + 1].getId()) {
                return false;
            }
        }
        return true;
    }
}