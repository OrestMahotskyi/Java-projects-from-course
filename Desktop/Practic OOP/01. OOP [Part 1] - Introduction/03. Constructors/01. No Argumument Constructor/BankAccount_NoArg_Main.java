public class BankAccount_NoArg_Main {
    public static void main(String[] args) {
        BankAccount_NoArg bankAccountNoArg = new BankAccount_NoArg();

        bankAccountNoArg.deposit(5000);
        bankAccountNoArg.deposit(5000);
        bankAccountNoArg.withdraw(2500);
    }
}
