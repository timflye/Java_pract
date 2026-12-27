public class UnsafeCounter {
    private int value;

    public UnsafeCounter(int startValue) {
        this.value = startValue;
    }

    public void decrement() {
        int current = value;
        Thread.yield();
        value = current - 1;
    }

    public int getValue() {
        return value;
    }
}
