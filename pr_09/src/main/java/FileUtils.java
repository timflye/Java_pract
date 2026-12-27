import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileUtils {
    public static void copy(Path src, Path dst) throws IOException {
        if (!Files.exists(src) || !Files.isRegularFile(src)) {
            throw new IOException("Исходный файл не существует: " + src);
        }

        Path parent = dst.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
    }
}
