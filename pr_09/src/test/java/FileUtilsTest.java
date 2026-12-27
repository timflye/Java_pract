import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class FileUtilsTest {
    @TempDir Path tempDir;

    @Test
    void copiesExistingFile() throws IOException {
        Path source = tempDir.resolve("source.txt");
        Path destination = tempDir.resolve("copy.txt");
        Files.writeString(source, "weather data");

        FileUtils.copy(source, destination);

        assertEquals("weather data", Files.readString(destination));
    }

    @Test
    void throwsWhenSourceDoesNotExist() {
        Path source = tempDir.resolve("missing.txt");
        Path destination = tempDir.resolve("copy.txt");

        assertThrows(IOException.class,
                () -> FileUtils.copy(source, destination));
    }
}
