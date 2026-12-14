package campus;

import java.util.Random;

public class SortingBenchmark {

    private static final int TRIALS = 5;

    public static void main(String[] args) {

        int[] sizes = {1000, 5000, 10000};
        String[] algorithms = {
            "Bubble Sort",
            "Selection Sort",
            "Insertion Sort",
            "Merge Sort",
            "Quick Sort"
        };

        System.out.println("==========================================");
        System.out.println("        SORTING ALGORITHM BENCHMARK       ");
        System.out.println("==========================================");
        System.out.println("Input Condition: Random integers (0 - 99,999), seed = 42");
        System.out.println("Trials per algorithm: " + TRIALS);

        for (int size : sizes) {

            // Generate one original dataset so all 5 algorithms use identical copies
            int[] original = generateData(size);

            System.out.println("\nDATA SIZE: " + size);
            System.out.println("------------------------------------------");

            String fastestName = "";
            double fastestTime = Double.MAX_VALUE;

            for (String name : algorithms) {
                double avgTime = benchmarkAlgorithm(name, original);
                System.out.printf("%-15s Average: %8.4f ms%n", name, avgTime);

                if (avgTime < fastestTime) {
                    fastestTime = avgTime;
                    fastestName = name;
                }
            }

            System.out.println("Fastest Algorithm: " + fastestName);
        }

        System.out.println("\n==========================================");
        System.out.println("           BENCHMARK COMPLETED            ");
        System.out.println("==========================================");
    }

    private static int[] generateData(int size) {
        int[] data = new int[size];
        Random random = new Random(42);

        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(100000);
        }

        return data;
    }

    private static double benchmarkAlgorithm(String name, int[] original) {
        // Warm-up run
        int[] warmup = original.clone();
        runSort(name, warmup);

        long totalTime = 0;

        for (int i = 0; i < TRIALS; i++) {
            int[] copy = original.clone();

            long start = System.nanoTime();
            runSort(name, copy);
            long end = System.nanoTime();

            if (!isSorted(copy)) {
                throw new IllegalStateException(
                    name + " produced incorrect output."
                );
            }

            totalTime += (end - start);
        }

        return totalTime / (double) TRIALS / 1_000_000.0;
    }

    private static void runSort(String name, int[] array) {
        if (name.equals("Bubble Sort")) {
            BubbleSort.sort(array);
        } else if (name.equals("Selection Sort")) {
            SelectionSort.sort(array);
        } else if (name.equals("Insertion Sort")) {
            InsertionSort.sort(array);
        } else if (name.equals("Merge Sort")) {
            MergeSort.sort(array);
        } else if (name.equals("Quick Sort")) {
            QuickSort.sort(array);
        }
    }

    private static boolean isSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1] > array[i]) {
                return false;
            }
        }
        return true;
    }
}