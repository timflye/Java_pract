import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputUtilsTest {

    @Test
    void parseFlightConvertsToUppercaseAndRemovesSpaces() {
        assertEquals("SU123", InputUtils.parseFlight(" su123 "));
    }

    @Test
    void parseFlightAcceptsValidFlightNumber() {
        assertEquals("ABC1234", InputUtils.parseFlight("abc1234"));
    }

    @Test
    void parseFlightRejectsEmptyInput() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> InputUtils.parseFlight("   ")
        );

        assertEquals("Номер рейса не может быть пустым", exception.getMessage());
    }

    @Test
    void parseFlightRejectsInvalidFormat() {
        assertThrows(
                IllegalArgumentException.class,
                () -> InputUtils.parseFlight("S12345")
        );
    }

    @Test
    void parseSeatConvertsInteger() {
        assertEquals(25, InputUtils.parseSeat("25"));
    }

    @Test
    void parseSeatRejectsNonNumericInput() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> InputUtils.parseSeat("место")
        );

        assertEquals("Номер места должен быть целым числом", exception.getMessage());
    }
}
