import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void stackWorksWithIntegerType() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void stackWorksWithStringType() {
        Stack<String> stack = new Stack<>();
        stack.push("Первый");
        stack.push("Второй");

        assertEquals("Второй", stack.pop());
        assertEquals("Первый", stack.pop());
    }

    @Test
    void popOnEmptyStackThrowsUncheckedException() {
        Stack<Integer> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, stack::pop);
    }

    @Test
    void peekReturnsLastElementWithoutRemovingIt() {
        Stack<String> stack = new Stack<>();
        stack.push("Счёт");

        assertEquals("Счёт", stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    void pushAllAcceptsProducerAndPopAllToAcceptsConsumer() {
        Stack<Integer> stack = new Stack<>();
        stack.pushAll(List.of(1, 2, 3));

        List<Number> destination = new ArrayList<>();
        stack.popAllTo(destination);

        assertEquals(List.of(3, 2, 1), destination);
        assertTrue(stack.isEmpty());
    }
}
