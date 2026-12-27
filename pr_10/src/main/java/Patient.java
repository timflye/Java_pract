import java.time.LocalDate;

public class Patient {
    private final String name;
    private final String ward;
    private final int age;
    private final LocalDate visitDate;

    public Patient(String name, String ward, int age, LocalDate visitDate) {
        if (name == null || name.isBlank() || ward == null || ward.isBlank()) {
            throw new IllegalArgumentException("Имя и отделение обязательны");
        }
        if (age < 0) throw new IllegalArgumentException("Возраст не может быть отрицательным");
        this.name = name;
        this.ward = ward;
        this.age = age;
        this.visitDate = visitDate;
    }

    public String getName() { return name; }
    public String getWard() { return ward; }
    public int getAge() { return age; }
    public LocalDate getVisitDate() { return visitDate; }

    @Override
    public String toString() {
        return name + ", отделение: " + ward + ", возраст: " + age
                + ", дата визита: " + visitDate;
    }
}
