public class Dog extends Animal {

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    @Override
    public void speak() {
        System.out.println("Собака говорит: Гав! Порода: " + breed);
    }

    public String getBreed() {
        return breed;
    }
}