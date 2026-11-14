import java.util.ArrayList;

public class FlightStorage {

    private ArrayList<Flight> flights = new ArrayList<>();

    // Добавление авиарейса
    public boolean add(Flight flight) {

        if (flights.contains(flight)) {
            System.out.println("Ошибка: такой рейс уже существует.");
            return false;
        }

        flights.add(flight);
        System.out.println("Авиарейс успешно добавлен.");
        return true;
    }
    // Вывод всех авиарейсов
    public void printAll() {

        if (flights.isEmpty()) {
            System.out.println("Список авиарейсов пуст.");
            return;
        }

        System.out.println("\nСписок авиарейсов:");

        for (Flight flight : flights) {
            System.out.println(flight);
        }
    }
    // Поиск по пункту отправления
    public void findByFrom(String from) {

        boolean found = false;

        for (Flight flight : flights) {

            if (flight.getFrom().equalsIgnoreCase(from)) {
                System.out.println(flight);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Авиарейсы из данного пункта не найдены.");
        }
    }
    // Поиск по коду рейса
    public Flight findByCode(String code) {

        for (Flight flight : flights) {

            if (flight.getCode().equalsIgnoreCase(code)) {
                return flight;
            }
        }

        return null;
    }
    // Удаление авиарейса
    public void remove(Flight flight) {

        if (flights.remove(flight)) {
            System.out.println("Авиарейс успешно удалён.");
        } else {
            System.out.println("Авиарейс не найден.");
        }
    }
}