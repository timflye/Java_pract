import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DirectoryScanner {
    public static List<Path> listFilesByExtension(Path directory,
                                                   String extension)
            throws IOException {
        if (!Files.isDirectory(directory)) {
            throw new IOException("Каталог не существует: " + directory);
        }

        String requiredExtension = extension.startsWith(".")
                ? extension.toLowerCase()
                : "." + extension.toLowerCase();

        try (Stream<Path> paths = Files.list(directory)) {
            return paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString()
                            .toLowerCase().endsWith(requiredExtension))
                    .sorted()
                    .collect(Collectors.toList());
        }
    }
}
