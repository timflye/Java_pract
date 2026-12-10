public class InputUtils {

    public static int parseSeat(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Номер места должен быть целым числом");
        }
    }

    public static String parseFlight(String input) {
        input = input.trim().toUpperCase();

        if (input.isEmpty()) {
            throw new IllegalArgumentException("Номер рейса не может быть пустым");
        }

        if (!input.matches("[A-Z]{2,3}\\d{1,4}")) {
            throw new IllegalArgumentException("Неверный формат рейса. Пример: SU123");
        }

        return input;
    }
}