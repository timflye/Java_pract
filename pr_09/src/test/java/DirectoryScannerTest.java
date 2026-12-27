import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DirectoryScannerTest {
    @TempDir Path tempDir;

    @Test
    void returnsOnlyFilesWithRequiredExtension() throws IOException {
        Files.writeString(tempDir.resolve("one.csv"), "a");
        Files.writeString(tempDir.resolve("two.txt"), "b");
        Files.createDirectory(tempDir.resolve("folder.csv"));

        List<Path> result =
                DirectoryScanner.listFilesByExtension(tempDir, ".csv");

        assertEquals(1, result.size());
        assertEquals("one.csv", result.get(0).getFileName().toString());
    }

    @Test
    void doesNotSearchNestedDirectories() throws IOException {
        Path nested = Files.createDirectory(tempDir.resolve("nested"));
        Files.writeString(nested.resolve("inside.csv"), "a");

        List<Path> result =
                DirectoryScanner.listFilesByExtension(tempDir, ".csv");

        assertTrue(result.isEmpty());
    }
}
