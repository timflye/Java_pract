public class App {

    public static void main(String[] args) {

        // Создание массива базового типа Animal
        Animal[] animals = {
            new Dog("Бобик", 3, "Овчарка"),
            new Cat("Мурка", 2, true),
            new Bird("Кеша", 1, true),
            new Dog("Рекс", 5, "Лабрадор"),
            new Cat("Барсик", 4, false),
            new Bird("Кеша", 2, false)
        };

        // Вывод информации и вызов методов поведения
        System.out.println("Список животных:");

        for (Animal animal : animals) {
            animal.info();
            animal.speak();
            System.out.println();
        }

        // Обработка собак
        System.out.println("Информация о собаках:");
        showDogs(animals);
    }

    // Отдельный метод для обработки собак
    public static void showDogs(Animal[] animals) {

        for (Animal animal : animals) {

            if (animal instanceof Dog dog) {
                System.out.println(
                    "Собака: " + dog.getName() +
                    ", порода: " + dog.getBreed()
                );
            }
        }
    }
}