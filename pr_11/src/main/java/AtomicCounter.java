import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounter {
    private final AtomicInteger value;

    public AtomicCounter(int startValue) {
        value = new AtomicInteger(startValue);
    }

    public void decrement() {
        value.decrementAndGet();
    }

    public int getValue() {
        return value.get();
    }
}
