import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PrinterTaskTest {
    @Test
    void createsSixMarkedLines() {
        PrinterTask task = new PrinterTask("transit", 6, 1);
        List<String> lines = task.createLines();

        assertEquals(6, lines.size());
        assertEquals("transit#printer-01#1", lines.get(0));
        assertEquals("transit#printer-01#6", lines.get(5));
    }
}
