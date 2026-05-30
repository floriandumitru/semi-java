public class BankAccount {

    private final String owner_name;
    private double balance;

    public BankAccount(String owner_name, double balance_i) {
        if (owner_name == null || owner_name.isBlank()) {
            throw new IllegalArgumentException("Nume nevalid (gol)");
        }
        if (balance_i < 0) {
            throw new IllegalArgumentException("Sold nevalid (<0)");
        }
        this.owner_name = owner_name;
        this.balance = balance_i;
    }

    public void deposit(double suma) {
        if (suma <= 0) {
            throw new IllegalArgumentException("Suma nevalida (<0)");
        }
        balance += suma;
        System.out.printf("%s a depus: %.2f. Sold actual: %.2f%n", owner_name, suma, balance);
    }

    public boolean withdraw(double suma) {
        if (suma <= 0) {
            throw new IllegalArgumentException("Suma nevalida (<0)");
        }
        if (suma > balance) {
            System.out.printf("%s nu poate retrage %.2f (Sold: %.2f)%n",
                    owner_name, suma, balance);
            return false;
        }
        balance -= suma;
        System.out.printf("%s a retras: %.2f. Sold actual: %.2f%n", owner_name, suma, balance);
        return true;
    }

    public double get_balance() {
        return balance;
    }

    public String get_owner_name() {
        return owner_name;
    }

    @Override
    public String toString() {
        return String.format("BankAccount{owner_name='%s', balance=%.2f}", owner_name, balance);
    }
}
