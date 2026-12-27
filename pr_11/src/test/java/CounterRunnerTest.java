import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CounterRunnerTest {
    @Test
    void synchronizedCounterReturnsReferenceValue() throws InterruptedException {
        assertEquals(0, CounterRunner.runSynchronized(4, 100_000, 400_000));
    }

    @Test
    void atomicCounterReturnsReferenceValue() throws InterruptedException {
        assertEquals(0, CounterRunner.runAtomic(4, 100_000, 400_000));
    }

    @Test
    void unsafeCounterFinishesWithValueInValidRange() throws InterruptedException {
        int result = CounterRunner.runUnsafe(4, 100_000, 400_000);
        assertTrue(result >= 0 && result <= 400_000);
    }

    @Test
    void synchronizedCounterWorksWithSmallInput() throws InterruptedException {
        assertEquals(0, CounterRunner.runSynchronized(2, 5, 10));
    }
}
