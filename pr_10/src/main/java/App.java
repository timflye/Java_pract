import java.io.IOException;
import java.nio.file.Path;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

public class App {
    public static void main(String[] args) {
        PatientService service = new PatientService();
        List<Patient> patients = service.getPatients();

        System.out.println("Пациентов: " + service.countPatients(patients));
        System.out.println("Средний возраст: " + service.averageAge(patients));
        System.out.println("Сумма возрастов: " + service.sumAge(patients));
        System.out.println("Есть пациенты 65+: " + service.hasSenior(patients));
        System.out.println("Все совершеннолетние: " + service.allAdults(patients));

        System.out.println("\nИмена пациентов 65+:");
        service.namesOfSeniorPatients(patients).forEach(System.out::println);

        System.out.println("\nГруппировка по отделениям:");
        for (Map.Entry<String, List<Patient>> entry :
                service.groupByWard(patients).entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().size());
        }

        System.out.println("\nЛучший результат через Optional.map/orElse:");
        System.out.println(service.optionalReport(patients));

        System.out.println("\nОбработка пустого списка:");
        List<Patient> empty = List.of();
        System.out.println(service.findBest(empty).map(Patient::getName)
                .orElse("Нет данных"));
        try {
            service.requiredBest(empty);
        } catch (NoSuchElementException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        Patient first = patients.get(0);
        System.out.println("\nДень визита Иванова: "
                + service.visitDay(first).getDisplayName(TextStyle.FULL, new Locale("ru")));

        try {
            List<Patient> fromFile = service.readPatients(
                    Path.of("data", "v05", "patients.csv"));
            System.out.println("\nПрочитано из файла: " + fromFile.size());
            System.out.println("Средний возраст по файлу: "
                    + service.averageAge(fromFile));
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
        }
    }
}
