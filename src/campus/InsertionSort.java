package campus;

public class InsertionSort {

    // Sorts a copy of the incident array by ID from smallest to largest
    public static Incident[] sortById(Incident[] incidents) {
        // Check if the input array is null
        if (incidents == null) {
            throw new IllegalArgumentException("Incident array cannot be null.");
        }

        // Make a copy so we do not change the original array
        Incident[] copy = new Incident[incidents.length];
        for (int i = 0; i < incidents.length; i++) {
            copy[i] = incidents[i];
        }

        // Pick each incident and slide it left into its proper sorted spot
        for (int i = 1; i < copy.length; i++) {
            Incident current = copy[i];
            int j = i - 1;

            // Shift incidents with bigger IDs one step to the right
            while (j >= 0 && copy[j].getId() > current.getId()) {
                copy[j + 1] = copy[j];
                j--;
            }

            // Place the current incident in the open spot
            copy[j + 1] = current;
        }

        return copy;
    }

    // Overloaded method for benchmarking identical int[] datasets
    public static void sort(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        for (int i = 1; i < array.length; i++) {
            int current = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > current) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = current;
        }
    }
}