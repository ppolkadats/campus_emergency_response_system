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

        
        long startTime = System.nanoTime();

        
        algorithm.run();

        long endTime = System.nanoTime();

        
        long elapsedTime = endTime - startTime;

        System.out.println(
            algorithmName + " execution time: "
            + elapsedTime + " nanoseconds"
        );

        return elapsedTime;
    }


    public static double toMilliseconds(long nanoseconds) {
        return nanoseconds / 1_000_000.0;
    }
}
