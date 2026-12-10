package campus;

import java.util.Arrays;

public class SortingSearchDemo {

    public static void main(String[] args) {

        // MERGE SORT TEST
        int[] mergeArray = {45, 12, 89, 23, 5, 67};

        System.out.println("===== MERGE SORT =====");
        System.out.println("Before: " +
            Arrays.toString(mergeArray));

        MergeSort.sort(mergeArray);

        System.out.println("After:  " +
            Arrays.toString(mergeArray));

        // QUICK SORT TEST
        int[] quickArray = {34, 10, 78, 2, 56, 19};

        System.out.println("\n===== QUICK SORT =====");
        System.out.println("Before: " +
            Arrays.toString(quickArray));

        QuickSort.sort(quickArray);

        System.out.println("After:  " +
            Arrays.toString(quickArray));

        // RECURSIVE BINARY SEARCH TEST
        int[] searchArray = {5, 12, 23, 45, 67, 89};

        int target = 45;

        System.out.println("\n===== RECURSIVE BINARY SEARCH =====");

        int result = RecursiveBinarySearch.search(
            searchArray,
            target,
            0,
            searchArray.length - 1
        );

        if (result != -1) {
            System.out.println("Target found at index: " + result);
        } else {
            System.out.println("Target not found.");
        }
    }
}