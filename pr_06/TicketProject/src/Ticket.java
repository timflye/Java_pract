public class Ticket {

    private String flight;
    private int seat;

    public Ticket(String flight, int seat) throws InvalidSeatException {
        this.flight = flight;

        if (seat < 1 || seat > 100) {
            throw new InvalidSeatException(
                "Место должно быть в диапазоне от 1 до 100"
            );
        }

        this.seat = seat;
    }

    public String getFlight() {
        return flight;
    }

    public int getSeat() {
        return seat;
    }

    public void book() throws InvalidSeatException {
        if (seat < 1 || seat > 100) {
            throw new InvalidSeatException("Недопустимое место");
        }

        System.out.println("Билет успешно забронирован!");
        System.out.println("Рейс: " + flight);
        System.out.println("Место: " + seat);
    }
}