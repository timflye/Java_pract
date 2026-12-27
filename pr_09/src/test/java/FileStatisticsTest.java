import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class FileStatisticsTest {
    @TempDir Path tempDir;

    @Test
    void calculatesLinesWordsAndCharacters() throws IOException {
        Path file = tempDir.resolve("data.txt");
        Files.writeString(file, "cold day\\nsnow falls");

        FileStatistics result = FileStatistics.calculate(file);

        assertEquals(2, result.getLines());
        assertEquals(4, result.getWords());
        assertEquals(19, result.getCharacters());
    }

    @Test
    void emptyFileHasZeroStatistics() throws IOException {
        Path file = tempDir.resolve("empty.txt");
        Files.writeString(file, "");

        FileStatistics result = FileStatistics.calculate(file);

        assertEquals(0, result.getLines());
        assertEquals(0, result.getWords());
        assertEquals(0, result.getCharacters());
    }
}
