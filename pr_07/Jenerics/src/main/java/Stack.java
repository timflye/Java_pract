import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;

/**
 * Обобщённый стек, работающий по принципу LIFO:
 * последним добавлен - первым извлечён.
 */
public class Stack<T> {
    private final ArrayList<T> elements = new ArrayList<>();

    public void push(T element) {
        elements.add(element);
    }

    public T pop() {
        if (elements.isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return elements.remove(elements.size() - 1);
    }

    public T peek() {
        if (elements.isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return elements.get(elements.size() - 1);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }

    // PECS: источник данных - Producer, поэтому используется extends.
    public void pushAll(Iterable<? extends T> source) {
        for (T element : source) {
            push(element);
        }
    }

    // PECS: получатель данных - Consumer, поэтому используется super.
    public void popAllTo(Collection<? super T> destination) {
        while (!isEmpty()) {
            destination.add(pop());
        }
    }
}
