public class Patient {
    private final String id;
    private final String name;
    private final String ward;
    private final int age;

    public Patient(String id, String name, String ward, int age) {
        if (id == null || id.isBlank() || name == null || name.isBlank()
                || ward == null || ward.isBlank() || age < 0) {
            throw new IllegalArgumentException("Некорректные данные пациента");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.ward = ward.trim();
        this.age = age;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getWard() { return ward; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + ward + " | " + age;
    }
}
