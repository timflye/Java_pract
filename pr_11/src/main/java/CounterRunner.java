public class CounterRunner {
    public static final int THREADS = 4;
    public static final int ITERATIONS = 100_000;
    public static final int START_VALUE = 400_000;

    public static int runUnsafe(int threads, int iterations, int startValue)
            throws InterruptedException {
        UnsafeCounter counter = new UnsafeCounter(startValue);
        Thread[] workers = new Thread[threads];

        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(() -> {
                for (int j = 0; j < iterations; j++) {
                    counter.decrement();
                }
            });
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }
        return counter.getValue();
    }

    public static int runSynchronized(int threads, int iterations,
                                      int startValue)
            throws InterruptedException {
        SynchronizedCounter counter = new SynchronizedCounter(startValue);
        Thread[] workers = new Thread[threads];

        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(() -> {
                for (int j = 0; j < iterations; j++) {
                    counter.decrement();
                }
            });
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }
        return counter.getValue();
    }

    public static int runAtomic(int threads, int iterations, int startValue)
            throws InterruptedException {
        AtomicCounter counter = new AtomicCounter(startValue);
        Thread[] workers = new Thread[threads];

        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(() -> {
                for (int j = 0; j < iterations; j++) {
                    counter.decrement();
                }
            });
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }
        return counter.getValue();
    }
}
