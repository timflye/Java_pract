import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WeatherFilter {
    public static int filterNegativeTemperatures(Path input, Path output)
            throws IOException {
        List<String> rows = Files.readAllLines(input, StandardCharsets.UTF_8);
        List<String> result = new ArrayList<>();

        if (!rows.isEmpty()) {
            result.add(rows.get(0));
        }

        int temperatureIndex = findTemperatureColumn(rows);
        if (temperatureIndex < 0) {
            throw new IOException("В файле не найден столбец temperature");
        }

        int count = 0;
        for (int i = 1; i < rows.size(); i++) {
            String row = rows.get(i);
            String[] columns = row.split(",", -1);

            if (columns.length <= temperatureIndex) {
                continue;
            }

            try {
                double temperature =
                        Double.parseDouble(columns[temperatureIndex].trim());
                if (temperature < 0) {
                    result.add(row);
                    count++;
                }
            } catch (NumberFormatException ignored) {
                // Строки с некорректной температурой пропускаются.
            }
        }

        Path parent = output.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.write(output, result, StandardCharsets.UTF_8);
        return count;
    }

    private static int findTemperatureColumn(List<String> rows) {
        if (rows.isEmpty()) {
            return -1;
        }

        String[] headers = rows.get(0).split(",", -1);
        for (int i = 0; i < headers.length; i++) {
            String header = headers[i].trim().toLowerCase();
            if (header.equals("temperature") || header.equals("temp")) {
                return i;
            }
        }
        return -1;
    }
}
