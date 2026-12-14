package campus;

import java.util.ArrayList;

public class SelectionSort {

    // Sort incidents by severity (1 = highest priority)
    public static void sortBySeverity(ArrayList<Incident> incidents) {

        int n = incidents.size();

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            // Find the incident with the smallest severity
            for (int j = i + 1; j < n; j++) {
                if (incidents.get(j).getSeverity()
                        < incidents.get(minIndex).getSeverity()) {
                    minIndex = j;
                }
            }

            // Swap the incidents
            Incident temp = incidents.get(i);
            incidents.set(i, incidents.get(minIndex));
            incidents.set(minIndex, temp);
        }
    }

    // Overloaded method for benchmarking identical int[] datasets
    public static void sort(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
    }
}