package campus;

public class RecursiveBinarySearch {

    public static int search(
        int[] array, int target, int low, int high) {

        if (low > high) {
            return -1;
        }

        int middle = low + (high - low) / 2;

        if (array[middle] == target) {
            return middle;
        }

        if (target < array[middle]) {
            return search(
                array, target, low, middle - 1);
        }

        return search(
            array, target, middle + 1, high);
    }
}