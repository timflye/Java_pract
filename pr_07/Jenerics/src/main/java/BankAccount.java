public class BankAccount implements Comparable<BankAccount> {
    private final String owner;
    private final double balance;

    public BankAccount(String owner, double balance) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Имя владельца не может быть пустым");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public int compareTo(BankAccount other) {
        return Double.compare(this.balance, other.balance);
    }

    @Override
    public String toString() {
        return owner + ": " + balance + " руб.";
    }
}
