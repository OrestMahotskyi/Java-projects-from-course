public class BankAccount_NoArg {
    private String accountTitle;
    private double balance;

    public BankAccount_NoArg() {
        accountTitle = "untitled";
        balance = 0;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: $" + amount);
        printAvailableBalance(balance);
    }
    public void printAvailableBalance(double balance) {
        System.out.println("Your balance is: " + balance);
    }
    public void withdraw(double amount) {
        if(balance <0) {
            System.out.println("Sorry you don't have any money");
            return;
        }
        balance-=amount;
        System.out.println("Withdraw successful");
        printAvailableBalance(balance);
    }
}
