public class Bank {
    private String owner;
    private double balance;
    private char currency;
    public Bank() {
        owner = "Orest";
        balance = 6000;
        currency = '$';
    }
    public void deposit(double amount) {
        System.out.println("you do deposit:" + balance + amount);
    }
    public double  getBallance() {
        return balance;
    }
    public void withdraw(double amount) {
        if(balance-amount <= balance) {
            System.out.println("my congratulation you withdraw:" + amount + "now you have:" + (balance -amount));
        } else {
            System.out.println("you don't have enough money");
        }

    }
    public void printAllInfo() {
        System.out.println("Name:" + owner);
        System.out.println("Balance:" + balance + " " + currency);
    }

}
