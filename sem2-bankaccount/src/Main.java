public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        BankAccount cont = new BankAccount("Florian", (double)6767.0F);
        cont.deposit(67);
        cont.withdraw(76);
    }
}