public class SynchronizedCounter {
    private int value;

    public SynchronizedCounter(int startValue) {
        this.value = startValue;
    }

    public synchronized void decrement() {
        value--;
    }

    public synchronized int getValue() {
        return value;
    }
}
