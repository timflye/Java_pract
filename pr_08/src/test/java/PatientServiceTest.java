import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PatientServiceTest {
    @Test
    void readsValidPatientLines() {
        List<Patient> patients = PatientService.readPatients("patients.txt");
        assertEquals(12, patients.size());
    }

    @Test
    void sortsTopThreeByAgeDescending() {
        List<Patient> patients = List.of(
                new Patient("1", "А", "А", 20),
                new Patient("2", "Б", "Б", 80),
                new Patient("3", "В", "В", 50),
                new Patient("4", "Г", "Г", 90)
        );
        List<Patient> top = PatientService.topThree(patients);
        assertEquals(3, top.size());
        assertEquals(90, top.get(0).getAge());
        assertEquals(80, top.get(1).getAge());
        assertEquals(50, top.get(2).getAge());
    }

    @Test
    void returnsEmptyTopForEmptyList() {
        assertTrue(PatientService.topThree(List.of()).isEmpty());
    }

    @Test
    void sumsSelectedNumericField() {
        List<Patient> patients = List.of(
                new Patient("1", "А", "А", 20),
                new Patient("2", "Б", "Б", 30)
        );
        double result = PatientService.sum(patients, patient -> patient.getAge());
        assertEquals(50.0, result);
    }

    @Test
    void sumOfEmptyListIsZero() {
        assertEquals(0.0, PatientService.sum(List.<Patient>of(), patient -> patient.getAge()));
    }
}
