import java.util.Objects;

public class Flight {

    private String code;
    private String from;
    private String to;
    private int seats;

    // Конструктор
    public Flight(String code, String from, String to, int seats) {

        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Код рейса не может быть пустым.");
        }

        if (from == null || from.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт отправления не может быть пустым.");
        }

        if (to == null || to.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым.");
        }

        if (seats < 0 || seats > 1000) {
            throw new IllegalArgumentException(
                "Количество мест должно быть от 0 до 1000."
            );
        }

        this.code = code.trim();
        this.from = from.trim();
        this.to = to.trim();
        this.seats = seats;
    }
    public String getCode() {
        return code;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public int getSeats() {
        return seats;
    }
    // Преобразование объекта в строку
    @Override
    public String toString() {
        return "Код рейса: " + code +
                " | Отправление: " + from +
                " | Назначение: " + to +
                " | Свободных мест: " + seats;
    }
    // Сравнение объектов по коду рейса
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Flight)) return false;

        Flight flight = (Flight) obj;
        return code.equalsIgnoreCase(flight.code);
    }
    @Override
    public int hashCode() {
        return Objects.hash(code.toLowerCase(java.util.Locale.ROOT));
    }
}