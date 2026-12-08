package campus;

public class RecursiveBinarySearch {

    // Search
    public static int search(int[] array, int target) {
        if (array == null || array.length == 0) {
            return -1;
        }

        return binarySearch(array, target, 0, array.length - 1);
    }

    // Recursive
    private static int binarySearch(
            int[] array, int target, int left, int right) {

        // Stop
        if (left > right) {
            return -1;
        }

        // Middle
        int middle = left + (right - left) / 2;

        // Found
        if (array[middle] == target) {
            return middle;
        }

        // Left
        if (target < array[middle]) {
            return binarySearch(array, target, left, middle - 1);
        }

        // Right
        return binarySearch(array, target, middle + 1, right);
    }
}
