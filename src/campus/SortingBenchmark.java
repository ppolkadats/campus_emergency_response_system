package campus;

import java.util.Arrays;
import java.util.Random;

public class SortingBenchmark {

    private static final int TRIALS = 5;

    public static void main(String[] args) {

        int[] sizes = {1000, 10000, 50000};

        System.out.println("======================================");
        System.out.println("       SORTING ALGORITHM BENCHMARK");
        System.out.println("======================================");
        System.out.println("Trials per algorithm: " + TRIALS);

        for (int size : sizes) {

            // Generate one original dataset
            int[] original = generateData(size);

            double mergeTime = benchmarkMerge(original);
            double quickTime = benchmarkQuick(original);

            System.out.println("\nDATA SIZE: " + size);
            System.out.printf(
                "Merge Sort Average: %.4f ms%n", mergeTime
            );
            System.out.printf(
                "Quick Sort Average: %.4f ms%n", quickTime
            );

            if (mergeTime < quickTime) {
                System.out.println("Faster Algorithm: Merge Sort");
            } else if (quickTime < mergeTime) {
                System.out.println("Faster Algorithm: Quick Sort");
            } else {
                System.out.println("Both have equal average time.");
            }
        }

        System.out.println("\n======================================");
        System.out.println("       BENCHMARK COMPLETED"     );
        System.out.println("======================================");
    }

    private static int[] generateData(int size) {

        int[] data = new int[size];
        Random random = new Random(42);

        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(100000);
        }

        return data;
    }

    private static double benchmarkMerge(int[] original) {

        // Warm-up
        int[] warmup = original.clone();
        MergeSort.sort(warmup);

        long totalTime = 0;

        for (int i = 0; i < TRIALS; i++) {

            int[] copy = original.clone();

            long start = System.nanoTime();
            MergeSort.sort(copy);
            long end = System.nanoTime();

            if (!isSorted(copy)) {
                throw new IllegalStateException(
                    "Merge Sort produced incorrect output."
                );
            }

            totalTime += end - start;
        }

        return totalTime / (double) TRIALS / 1_000_000.0;
    }

    private static double benchmarkQuick(int[] original) {

        // Warm-up
        int[] warmup = original.clone();
        QuickSort.sort(warmup);

        long totalTime = 0;

        for (int i = 0; i < TRIALS; i++) {

            int[] copy = original.clone();

            long start = System.nanoTime();
            QuickSort.sort(copy);
            long end = System.nanoTime();

            if (!isSorted(copy)) {
                throw new IllegalStateException(
                    "Quick Sort produced incorrect output."
                );
            }

            totalTime += end - start;
        }

        return totalTime / (double) TRIALS / 1_000_000.0;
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