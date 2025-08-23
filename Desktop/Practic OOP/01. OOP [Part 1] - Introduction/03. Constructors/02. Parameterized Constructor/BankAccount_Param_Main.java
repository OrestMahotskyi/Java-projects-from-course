public class BankAccount_Param_Main {
    public static void main(String[] args) {
        BankAccount_Param bankAccountParam = new BankAccount_Param("none", 20000);
        bankAccountParam.printAvaliableBalance();
        bankAccountParam.withdraw(19000);
        bankAccountParam.deposit(1000);
    }
}
