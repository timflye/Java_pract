import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PairTest {

    @Test
    void factoryMethodCreatesPair() {
        Pair<String, Integer> pair = Pair.of("Счета", 3);

        assertEquals("Счета", pair.getFirst());
        assertEquals(3, pair.getSecond());
    }

    @Test
    void pairsWithSameValuesAreEqual() {
        Pair<String, Integer> first = Pair.of("Банк", 10);
        Pair<String, Integer> second = Pair.of("Банк", 10);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}
