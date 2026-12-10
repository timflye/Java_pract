import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void comparesAccountsByBalance() {
        BankAccount smaller = new BankAccount("Иван", 1000);
        BankAccount larger = new BankAccount("Мария", 2000);

        assertTrue(smaller.compareTo(larger) < 0);
        assertTrue(larger.compareTo(smaller) > 0);
    }

    @Test
    void rejectsNegativeBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount("Иван", -1));
    }
}
