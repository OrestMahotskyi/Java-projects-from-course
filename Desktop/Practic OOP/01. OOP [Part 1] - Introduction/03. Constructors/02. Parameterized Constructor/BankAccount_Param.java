public class BankAccount_Param {
    private String accountTitle;
    private double balance;

    public BankAccount_Param(String title, double initialBankBalance) {
        accountTitle = title;
        balance = initialBankBalance;
    }
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: $" + balance);
        printAvaliableBalance();
    }
    public void printAvaliableBalance() {
        System.out.println("Now you have: $" + balance);
    }
    public void withdraw(double amount) {
        if(balance <= 0) {
            System.out.println("you don't have any money");
            return;
        }
        balance -= amount;
        System.out.println("You withdraw: $" + amount);
        printAvaliableBalance();
    }
}
