import java.util.*;
import java.util.function.*;

public class PatientService {
    public static List<Patient> readPatients(String fileName) {
        List<Patient> patients = new ArrayList<>();
        try (Scanner scanner = new Scanner(new java.io.File(fileName), "UTF-8")) {
            int lineNumber = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineNumber++;
                if (line.isBlank()) {
                    System.out.println("Строка " + lineNumber + " пропущена: пустая строка.");
                    continue;
                }
                String[] parts = line.split(";", -1);
                if (parts.length != 4) {
                    System.out.println("Строка " + lineNumber + " пропущена: неверный формат.");
                    continue;
                }
                try {
                    int age = Integer.parseInt(parts[3].trim());
                    patients.add(new Patient(parts[0], parts[1], parts[2], age));
                } catch (RuntimeException e) {
                    System.out.println("Строка " + lineNumber + " пропущена: " + e.getMessage());
                }
            }
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Файл не найден: " + fileName);
        }
        return patients;
    }

    public static <T> double sum(List<T> values, Calculation<T> calculation) {
        double result = 0;
        for (T value : values) {
            result += calculation.calculate(value);
        }
        return result;
    }

    public static void printGroupInfo(List<Patient> patients) {
        Map<String, List<Patient>> groups = new HashMap<>();
        for (Patient patient : patients) {
            groups.computeIfAbsent(patient.getWard(), key -> new ArrayList<>()).add(patient);
        }

        System.out.println("\nГруппировка по отделениям:");
        for (Map.Entry<String, List<Patient>> entry : groups.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue().size());
        }
    }

    public static void printUniqueNames(List<Patient> patients) {
        Set<String> names = new HashSet<>();
        for (Patient patient : patients) {
            names.add(patient.getName());
        }
        System.out.println("\nУникальных имён пациентов: " + names.size());
        System.out.println("Размер исходного списка: " + patients.size());
    }

    public static List<Patient> topThree(List<Patient> patients) {
        List<Patient> sorted = new ArrayList<>(patients);
        sorted.sort(Comparator.comparingInt(Patient::getAge).reversed());
        return sorted.subList(0, Math.min(3, sorted.size()));
    }

    public static void runFunctionalTasks(List<Patient> patients) {
        Predicate<Patient> olderThan60 = patient -> patient.getAge() > 60;
        Predicate<Patient> olderThan100 = patient -> patient.getAge() > 100;

        List<Patient> firstSelection = new ArrayList<>();
        List<Patient> emptySelection = new ArrayList<>();
        for (Patient patient : patients) {
            if (olderThan60.test(patient)) firstSelection.add(patient);
            if (olderThan100.test(patient)) emptySelection.add(patient);
        }

        Function<Patient, String> reportFunction =
                patient -> patient.getId() + " | " + patient.getName()
                        + " | возраст: " + patient.getAge();
        Consumer<String> printer = System.out::println;

        System.out.println("\nПациенты старше 60 лет:");
        for (Patient patient : firstSelection) {
            printer.accept(reportFunction.apply(patient));
        }
        System.out.println("Количество: " + firstSelection.size());

        System.out.println("\nПациенты старше 100 лет:");
        for (Patient patient : emptySelection) {
            printer.accept(reportFunction.apply(patient));
        }
        System.out.println("Количество: " + emptySelection.size());

        Calculation<Patient> ageCalculation = patient -> patient.getAge();
        double sourceSum = sum(patients, ageCalculation);
        double selectedSum = sum(firstSelection, ageCalculation);
        double emptySum = sum(emptySelection, ageCalculation);

        System.out.println("\nСумма возрастов исходного списка: " + sourceSum);
        System.out.println("Сумма возрастов отобранного списка: " + selectedSum);
        System.out.println("Сумма возрастов пустого списка: " + emptySum);
    }
}
