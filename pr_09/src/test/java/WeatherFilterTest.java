import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class WeatherFilterTest {
    @TempDir Path tempDir;

    @Test
    void selectsOnlyNegativeTemperatures() throws IOException {
        Path input = tempDir.resolve("weather.csv");
        Path output = tempDir.resolve("output.txt");
        Files.writeString(input,
                "city,date,temperature\\n"
                + "Хабаровск,2026-01-01,-18\\n"
                + "Москва,2026-01-01,2\\n"
                + "Якутск,2026-01-01,-35\\n");

        int count = WeatherFilter.filterNegativeTemperatures(input, output);
        String result = Files.readString(output);

        assertEquals(2, count);
        assertTrue(result.contains("Хабаровск"));
        assertTrue(result.contains("Якутск"));
        assertFalse(result.contains("Москва"));
    }

    @Test
    void rejectsFileWithoutTemperatureColumn() throws IOException {
        Path input = tempDir.resolve("wrong.csv");
        Path output = tempDir.resolve("output.txt");
        Files.writeString(input, "city,date\\nХабаровск,2026-01-01");

        assertThrows(IOException.class,
                () -> WeatherFilter.filterNegativeTemperatures(input, output));
    }
}
