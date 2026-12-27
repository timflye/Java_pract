import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class App {
    public static void main(String[] args) {
        System.out.println("Задание 1. Потоки и join");
        int k = 5;
        int m = 6;
        List<Thread> printers = new ArrayList<>();

        for (int i = 1; i <= k; i++) {
            Thread thread = new Thread(
                    new PrinterTask("transit", m, i),
                    String.format("printer-%02d", i));
            printers.add(thread);
            thread.start();
        }

        for (Thread thread : printers) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Ожидание потоков прервано");
                return;
            }
        }

        System.out.println("\nЗадание 2. Гонка данных");
        try {
            int unsafe = CounterRunner.runUnsafe(4, 100_000, 400_000);
            int synchronizedResult =
                    CounterRunner.runSynchronized(4, 100_000, 400_000);
            int atomic = CounterRunner.runAtomic(4, 100_000, 400_000);

            System.out.println("Unsafe result: " + unsafe);
            System.out.println("synchronized result: " + synchronizedResult);
            System.out.println("AtomicInteger result: " + atomic);
            System.out.println("Эталон: 0");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Вычисление прервано");
            return;
        }

        System.out.println("\nЗадание 3. ExecutorService и Future");
        try {
            int primeCount = PrimeCounter.countPrimes(50_000, 5);
            System.out.println("Простых чисел от 1 до 50000: " + primeCount);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Подсчёт прерван");
        } catch (ExecutionException e) {
            System.out.println("Ошибка задачи: " + e.getCause());
        }
    }
}
