import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BubbleSortTest {

    @Test
    void sortsIntegerArray() {
        Integer[] numbers = {5, 1, 4, 2, 8};

        BubbleSort.sort(numbers);

        assertArrayEquals(new Integer[]{1, 2, 4, 5, 8}, numbers);
    }

    @Test
    void sortsStringArray() {
        String[] names = {"Пётр", "Анна", "Иван"};

        BubbleSort.sort(names);

        assertArrayEquals(new String[]{"Анна", "Иван", "Пётр"}, names);
    }

    @Test
    void sortsBankAccountsByBalance() {
        BankAccount[] accounts = {
                new BankAccount("Иван", 15000),
                new BankAccount("Мария", 32000),
                new BankAccount("Пётр", 8500)
        };

        BubbleSort.sort(accounts);

        assertEquals("Пётр", accounts[0].getOwner());
        assertEquals("Иван", accounts[1].getOwner());
        assertEquals("Мария", accounts[2].getOwner());
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        Integer[] empty = {};
        Integer[] one = {7};

        assertDoesNotThrow(() -> BubbleSort.sort(empty));
        assertDoesNotThrow(() -> BubbleSort.sort(one));
        assertArrayEquals(new Integer[]{7}, one);
    }
}
