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
}
