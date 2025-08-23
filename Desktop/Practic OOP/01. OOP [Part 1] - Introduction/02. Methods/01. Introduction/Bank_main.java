public class Bank_main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.deposit(5000);
        bank.withdraw(5000);
        bank.getBallance();
        bank.printAllInfo();

    }
}
