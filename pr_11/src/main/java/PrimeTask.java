import java.util.concurrent.Callable;

public class PrimeTask implements Callable<Integer> {
    private final int start;
    private final int end;

    public PrimeTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public Integer call() {
        int count = 0;
        for (int number = start; number <= end; number++) {
            if (isPrime(number)) {
                count++;
            }
        }
        return count;
    }

    public static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }
}
