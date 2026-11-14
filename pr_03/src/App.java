public class App {

    public static void main(String[] args) {

        // Создание хранилища
        FlightStorage storage = new FlightStorage();

        // Создание авиарейсов
        Flight flight1 = new Flight("SU100", "Москва", "Санкт-Петербург", 25);
        Flight flight2 = new Flight("SU200", "Москва", "Сочи", 40);
        Flight flight3 = new Flight("S7001", "Хабаровск", "Москва", 15);
        Flight flight4 = new Flight("U6001", "Владивосток", "Хабаровск", 30);

        // Добавление авиарейсов
        System.out.println("Добавление авиарейсов:");
        storage.add(flight1);
        storage.add(flight2);
        storage.add(flight3);
        storage.add(flight4);

        // Вывод всех авиарейсов
        System.out.println("\nВсе авиарейсы:");
        storage.printAll();

        // Поиск по пункту отправления
        System.out.println("\nПоиск рейсов из Москвы:");
        storage.findByFrom("Москва");

        // Удаление авиарейса
        System.out.println("\nУдаление авиарейса SU100:");
        storage.remove(flight1);

        // Повторный вывод
        System.out.println("\nАвиарейсы после удаления:");
        storage.printAll();
    }
}