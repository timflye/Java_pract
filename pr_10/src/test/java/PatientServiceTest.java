import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class PatientServiceTest {
    private final PatientService service = new PatientService();

    @TempDir Path tempDir;

    @Test
    void createsAtLeastTenPatients() {
        assertTrue(service.getPatients().size() >= 10);
    }

    @Test
    void filtersAndSortsSeniorNames() {
        List<String> names = service.namesOfSeniorPatients(service.getPatients());
        assertTrue(names.contains("Иванов"));
        assertEquals(names.stream().sorted().toList(), names);
    }

    @Test
    void calculatesCountSumAndAverage() {
        List<Patient> patients = List.of(
                new Patient("А", "Терапия", 20, LocalDate.of(2026, 1, 1)),
                new Patient("Б", "Хирургия", 40, LocalDate.of(2026, 1, 2)));
        assertEquals(2, service.countPatients(patients));
        assertEquals(60, service.sumAge(patients));
        assertEquals(30.0, service.averageAge(patients));
    }

    @Test
    void checksAnyMatchAndAllMatch() {
        List<Patient> patients = service.getPatients();
        assertTrue(service.hasSenior(patients));
        assertTrue(service.allAdults(patients));
    }

    @Test
    void groupsByWard() {
        Map<String, List<Patient>> groups =
                service.groupByWard(service.getPatients());
        assertTrue(groups.containsKey("Терапия"));
        assertTrue(groups.get("Терапия").size() >= 1);
    }

    @Test
    void findsOldestPatient() {
        assertEquals(90, service.findBest(service.getPatients()).orElseThrow().getAge());
    }

    @Test
    void optionalReturnsFallbackForEmptyList() {
        assertEquals("Нет данных", service.optionalReport(List.of()));
    }

    @Test
    void orElseThrowThrowsForEmptyList() {
        assertThrows(NoSuchElementException.class,
                () -> service.requiredBest(List.of()));
    }

    @Test
    void returnsVisitDayOfWeek() {
        Patient patient = new Patient("Тест", "Терапия", 30,
                LocalDate.of(2026, 12, 25));
        assertEquals(DayOfWeek.FRIDAY, service.visitDay(patient));
    }

    @Test
    void readsPatientsUsingFileLinesStream() throws IOException {
        Path file = tempDir.resolve("patients.csv");
        Files.writeString(file,
                "name,ward,age,visitDate\n"
                + "Иванов,Терапия,70,2026-12-25\n"
                + "Петров,Хирургия,40,2026-12-26\n");
        assertEquals(2, service.readPatients(file).size());
    }
}
