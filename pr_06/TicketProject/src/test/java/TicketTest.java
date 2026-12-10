import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class TicketTest {

    @Test
    void constructorAcceptsFirstAndLastSeats() throws InvalidSeatException {
        Ticket firstSeat = new Ticket("SU123", 1);
        Ticket lastSeat = new Ticket("SU123", 100);

        assertEquals(1, firstSeat.getSeat());
        assertEquals(100, lastSeat.getSeat());
    }

    @Test
    void constructorRejectsSeatBelowAllowedRange() {
        InvalidSeatException exception = assertThrows(
                InvalidSeatException.class,
                () -> new Ticket("SU123", 0)
        );

        assertEquals("Место должно быть в диапазоне от 1 до 100",
                exception.getMessage());
    }

    @Test
    void constructorRejectsSeatAboveAllowedRange() {
        assertThrows(
                InvalidSeatException.class,
                () -> new Ticket("SU123", 101)
        );
    }

    @Test
    void gettersReturnTicketData() throws InvalidSeatException {
        Ticket ticket = new Ticket("SU123", 42);

        assertEquals("SU123", ticket.getFlight());
        assertEquals(42, ticket.getSeat());
    }

    @Test
    void bookPrintsSuccessfulBookingMessage() throws InvalidSeatException {
        Ticket ticket = new Ticket("SU123", 42);
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            ticket.book();
        } finally {
            System.setOut(originalOut);
        }

        String printedText = output.toString(StandardCharsets.UTF_8);

        assertTrue(printedText.contains("Билет успешно забронирован!"));
        assertTrue(printedText.contains("Рейс: SU123"));
        assertTrue(printedText.contains("Место: 42"));
    }
}
