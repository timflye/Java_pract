import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа 7. Банк ===");

        Stack<BankAccount> accountStack = new Stack<>();

        accountStack.push(new BankAccount("Иван", 15000));
        accountStack.push(new BankAccount("Мария", 32000));
        accountStack.push(new BankAccount("Пётр", 8500));

        System.out.println("\nИзвлечение счетов из стека:");
        while (!accountStack.isEmpty()) {
            System.out.println(accountStack.pop());
        }

        BankAccount[] accounts = {
                new BankAccount("Иван", 15000),
                new BankAccount("Мария", 32000),
                new BankAccount("Пётр", 8500)
        };

        BubbleSort.sort(accounts);

        System.out.println("\nСчета, отсортированные по балансу:");
        for (BankAccount account : accounts) {
            System.out.println(account);
        }

        Pair<String, Integer> bankInfo = Pair.of("Количество счетов", accounts.length);
        System.out.println("\nПара: " + bankInfo);

        Stack<Integer> numberStack = new Stack<>();
        numberStack.pushAll(List.of(10, 20, 30));

        List<Number> numbers = new ArrayList<>();
        numberStack.popAllTo(numbers);
        System.out.println("Числа, перенесённые из стека: " + numbers);
    }
}
