package campus;

public class BenchmarkRunner {

    public static long measure(
            String algorithmName,
            Runnable algorithm) {

        if (algorithm == null) {
            throw new IllegalArgumentException(
                "Algorithm cannot be null."
            );
        }

        // Start
        long startTime = System.nanoTime();

        // Run
        algorithm.run();

        long endTime = System.nanoTime();

        // Result
        long elapsedTime = endTime - startTime;

        System.out.println(
            algorithmName + " execution time: "
            + elapsedTime + " nanoseconds"
        );

        return elapsedTime;
    }

    // Convert
    public static double toMilliseconds(long nanoseconds) {
        return nanoseconds / 1_000_000.0;
    }
}
