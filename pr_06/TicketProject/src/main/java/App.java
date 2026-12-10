import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static boolean debug = false;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=== СИСТЕМА БРОНИРОВАНИЯ БИЛЕТОВ ===");
            System.out.println("1. book - забронировать билет");
            System.out.println("2. parseFlight - проверить номер рейса");
            System.out.println("3. debug - переключить режим отладки");
            System.out.println("4. exit - выход");
            System.out.print("Выберите команду: ");

            String command = scanner.nextLine().trim();

            try {
                switch (command) {
                    case "1":
                    case "book":
                        bookTicket();
                        break;

                    case "2":
                    case "parseFlight":
                        checkFlight();
                        break;

                    case "3":
                    case "debug":
                        debug = !debug;
                        System.out.println("Debug: " + (debug ? "ON" : "OFF"));
                        break;

                    case "4":
                    case "exit":
                        System.out.println("Выход из программы.");
                        return;

                    default:
                        System.out.println("Неизвестная команда.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());

                if (debug) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static void bookTicket() throws InvalidSeatException, IOException {

        System.out.print("Введите номер рейса: ");
        String flight = InputUtils.parseFlight(scanner.nextLine());

        System.out.print("Введите номер места (1-100): ");
        int seat = InputUtils.parseSeat(scanner.nextLine());

        Ticket ticket = new Ticket(flight, seat);
        ticket.book();

        writeLog("Билет забронирован: рейс " + flight + ", место " + seat);
    }

    private static void checkFlight() throws IOException {

        System.out.print("Введите номер рейса: ");
        String flight = InputUtils.parseFlight(scanner.nextLine());

        System.out.println("Номер рейса корректен: " + flight);

        writeLog("Проверен номер рейса: " + flight);
    }

    private static void writeLog(String message) throws IOException {

        String line = java.time.LocalDateTime.now()
                + " | " + message + System.lineSeparator();

        Files.writeString(
                Path.of("log.txt"),
                line,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }
}