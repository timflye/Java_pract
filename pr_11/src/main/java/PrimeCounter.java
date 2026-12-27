import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class PrimeCounter {
    public static final int LIMIT = 50_000;
    public static final int SEGMENTS = 5;

    public static int countPrimes(int limit, int segments)
            throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newCachedThreadPool();
        List<Future<Integer>> futures = new ArrayList<>();

        try {
            int segmentSize = limit / segments;
            for (int i = 0; i < segments; i++) {
                int start = i * segmentSize + 1;
                int end = (i == segments - 1)
                        ? limit : (i + 1) * segmentSize;
                Callable<Integer> task = new PrimeTask(start, end);
                futures.add(executor.submit(task));
            }

            int total = 0;
            for (Future<Integer> future : futures) {
                total += future.get();
            }
            return total;
        } finally {
            executor.shutdown();
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        }
    }
}
