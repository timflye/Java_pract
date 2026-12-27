import java.util.ArrayList;
import java.util.List;

public class PrinterTask implements Runnable {
    private final String topic;
    private final int rows;
    private final int printerNumber;

    public PrinterTask(String topic, int rows, int printerNumber) {
        this.topic = topic;
        this.rows = rows;
        this.printerNumber = printerNumber;
    }

    public List<String> createLines() {
        List<String> result = new ArrayList<>();
        String threadId = String.format("printer-%02d", printerNumber);
        for (int i = 1; i <= rows; i++) {
            result.add(topic + "#" + threadId + "#" + i);
        }
        return result;
    }

    @Override
    public void run() {
        for (String line : createLines()) {
            System.out.println(line);
        }
    }
}
