package campus;

public class RecursiveBinarySearch {

    public static int search(int[] array, int target) {
        if (array == null || array.length == 0) {
            return -1;
        }

        return binarySearch(array, target, 0, array.length - 1);
    }

    private static int binarySearch(
            int[] array, int target, int left, int right) {

        if (left > right) {
            return -1;
        }

        int middle = left + (right - left) / 2;

        if (array[middle] == target) {
            return middle;
        }

        if (target < array[middle]) {
            return binarySearch(array, target, left, middle - 1);
        }

        return binarySearch(array, target, middle + 1, right);
    }
}
