import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileStatistics {
    private final int lines;
    private final int words;
    private final int characters;

    public FileStatistics(int lines, int words, int characters) {
        this.lines = lines;
        this.words = words;
        this.characters = characters;
    }

    public static FileStatistics calculate(Path file) throws IOException {
        String content = Files.readString(file);
        List<String> rows = Files.readAllLines(file);

        int words = 0;
        for (String row : rows) {
            String trimmed = row.trim();
            if (!trimmed.isEmpty()) {
                words += trimmed.split("\\s+").length;
            }
        }

        return new FileStatistics(rows.size(), words, content.length());
    }

    public int getLines() {
        return lines;
    }

    public int getWords() {
        return words;
    }

    public int getCharacters() {
        return characters;
    }

    @Override
    public String toString() {
        return "Строк: " + lines + ", слов: " + words
                + ", символов: " + characters;
    }
}
