public class Animal {

    private String name;
    private int age;

    // Конструктор
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Метод вывода информации      System.out.println("Имя: " 
    public final void info() {
  + name + ", возраст: " + age);
    }

    // Метод поведения
    public void speak() {
        System.out.println("Животное издаёт звук.");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}