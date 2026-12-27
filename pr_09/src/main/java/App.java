import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Path input = Path.of("data", "v05", "weather.csv");
        Path copy = Path.of("data", "v05", "weather_copy.csv");
        Path output = Path.of("output.txt");

        try {
            FileUtils.copy(input, copy);
            System.out.println("Копия файла создана: " + copy);

            FileStatistics statistics = FileStatistics.calculate(input);
            System.out.println("Статистика входного файла:");
            System.out.println(statistics);

            int filtered = WeatherFilter.filterNegativeTemperatures(
                    input, output);
            System.out.println("Строк с температурой ниже 0: " + filtered);
            System.out.println("Результат записан в " + output);

            List<Path> csvFiles = DirectoryScanner.listFilesByExtension(
                    Path.of("data", "v05"), ".csv");
            System.out.println("CSV-файлы в каталоге:");
            for (Path file : csvFiles) {
                System.out.println(file.getFileName());
            }
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
