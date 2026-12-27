import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PatientService {
    public List<Patient> getPatients() {
        return new ArrayList<>(List.of(
            new Patient("Иванов", "Терапия", 72, LocalDate.of(2026, 12, 22)),
            new Patient("Петров", "Хирургия", 54, LocalDate.of(2026, 12, 23)),
            new Patient("Сидоров", "Терапия", 68, LocalDate.of(2026, 12, 24)),
            new Patient("Смирнова", "Кардиология", 81, LocalDate.of(2026, 12, 25)),
            new Patient("Кузнецов", "Хирургия", 43, LocalDate.of(2026, 12, 26)),
            new Patient("Попова", "Терапия", 65, LocalDate.of(2026, 12, 27)),
            new Patient("Васильев", "Кардиология", 77, LocalDate.of(2026, 12, 28)),
            new Patient("Михайлова", "Терапия", 59, LocalDate.of(2026, 12, 29)),
            new Patient("Фёдоров", "Хирургия", 90, LocalDate.of(2026, 12, 30)),
            new Patient("Соколова", "Кардиология", 66, LocalDate.of(2026, 12, 31)),
            new Patient("Алексеев", "Терапия", 34, LocalDate.of(2027, 1, 5)),
            new Patient("Николаева", "Хирургия", 70, LocalDate.of(2027, 1, 6))
        ));
    }

    // Конвейер 1: отбор пациентов старше 65 лет, получение имён и сортировка.
    public List<String> namesOfSeniorPatients(List<Patient> patients) {
        return patients.stream()
                .filter(p -> p.getAge() >= 65)
                .map(Patient::getName)
                .sorted()
                .collect(Collectors.toList());
    }

    // Конвейер 2: отбор пациентов старше 65 лет и сортировка по возрасту.
    public List<Patient> seniorsByAge(List<Patient> patients) {
        return patients.stream()
                .filter(p -> p.getAge() >= 65)
                .map(p -> p)
                .sorted(Comparator.comparingInt(Patient::getAge).reversed())
                .collect(Collectors.toList());
    }

    // Конвейер 3: преобразование пациентов в строки и сортировка.
    public List<String> patientDescriptions(List<Patient> patients) {
        return patients.stream()
                .filter(p -> p.getVisitDate() != null)
                .map(Patient::toString)
                .sorted()
                .collect(Collectors.toList());
    }

    public double averageAge(List<Patient> patients) {
        return patients.stream().mapToInt(Patient::getAge).average().orElse(0);
    }

    public int sumAge(List<Patient> patients) {
        return patients.stream().mapToInt(Patient::getAge).sum();
    }

    public long countPatients(List<Patient> patients) {
        return patients.stream().count();
    }

    public boolean hasSenior(List<Patient> patients) {
        return patients.stream().anyMatch(p -> p.getAge() >= 65);
    }

    public boolean allAdults(List<Patient> patients) {
        return patients.stream().allMatch(p -> p.getAge() >= 18);
    }

    public Map<String, List<Patient>> groupByWard(List<Patient> patients) {
        return patients.stream().collect(Collectors.groupingBy(Patient::getWard));
    }

    public Optional<Patient> findBest(List<Patient> patients) {
        return patients.stream().max(Comparator.comparingInt(Patient::getAge));
    }

    public String optionalReport(List<Patient> patients) {
        return findBest(patients)
                .map(p -> p.getName() + " (" + p.getAge() + " лет)")
                .orElse("Нет данных");
    }

    public Patient requiredBest(List<Patient> patients) {
        return findBest(patients).orElseThrow(
                () -> new NoSuchElementException("Нет данных для выбора лучшего пациента"));
    }

    public DayOfWeek visitDay(Patient patient) {
        return patient.getVisitDate().getDayOfWeek();
    }

    // Чтение файла с использованием Files.lines и Stream.
    public List<Patient> readPatients(Path file) throws IOException {
        try (Stream<String> lines = Files.lines(file)) {
            return lines.skip(1)
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .map(line -> line.split(",", -1))
                    .filter(parts -> parts.length == 4)
                    .map(parts -> new Patient(parts[0].trim(), parts[1].trim(),
                            Integer.parseInt(parts[2].trim()),
                            LocalDate.parse(parts[3].trim())))
                    .collect(Collectors.toList());
        }
    }
}
