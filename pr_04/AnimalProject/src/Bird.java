public class Bird extends Animal {

    private boolean canFly;

    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
    }

    @Override
    public void speak() {
        System.out.println("Птица поёт: Чирик! Умеет летать: " + (canFly ? "да" : "нет"));
    }
}