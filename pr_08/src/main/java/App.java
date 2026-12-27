import java.util.List;

public class App {
    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "patients.txt";
        List<Patient> patients = PatientService.readPatients(fileName);

        System.out.println("Загружено пациентов: " + patients.size());
        System.out.println("\nСписок пациентов:");
        for (Patient patient : patients) {
            System.out.println(patient);
        }

        PatientService.printGroupInfo(patients);
        PatientService.printUniqueNames(patients);

        System.out.println("\nТоп-3 пациента по возрасту (по убыванию):");
        List<Patient> top = PatientService.topThree(patients);
        for (Patient patient : top) {
            System.out.println(patient);
        }

        PatientService.runFunctionalTasks(patients);
    }
}
