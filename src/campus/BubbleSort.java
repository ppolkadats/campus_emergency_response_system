package campus;

import java.util.ArrayList;

public class BubbleSort {

    // Sort incidents from highest to lowest priority
    // Severity 1 is critical, while severity 4 is low
    public static void sortBySeverity(ArrayList<Incident> incidents) {

        int n = incidents.size();

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (incidents.get(j).getSeverity() >
                    incidents.get(j + 1).getSeverity()) {

                    Incident temp = incidents.get(j);

                    incidents.set(j, incidents.get(j + 1));
                    incidents.set(j + 1, temp);

                    swapped = true;
                }
            }

            // Stop early if the list is already sorted
            if (!swapped) {
                break;
            }
        }
    }

    // Overloaded method for benchmarking identical int[] datasets
    public static void sort(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}