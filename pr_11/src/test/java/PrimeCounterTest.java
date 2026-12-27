import org.junit.jupiter.api.Test;
import java.util.concurrent.ExecutionException;
import static org.junit.jupiter.api.Assertions.*;

class PrimeCounterTest {
    @Test
    void countsPrimesToTen() throws InterruptedException, ExecutionException {
        assertEquals(4, PrimeCounter.countPrimes(10, 5));
    }

    @Test
    void countsPrimesToFiftyThousand() throws InterruptedException, ExecutionException {
        assertEquals(5133, PrimeCounter.countPrimes(50_000, 5));
    }

    @Test
    void identifiesPrimeNumbers() {
        assertTrue(PrimeTask.isPrime(2));
        assertTrue(PrimeTask.isPrime(97));
        assertFalse(PrimeTask.isPrime(1));
        assertFalse(PrimeTask.isPrime(100));
    }
}
