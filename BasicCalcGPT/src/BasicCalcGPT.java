import java.util.Scanner;

public class BasicCalcGPT {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String num1 = input.nextLine();
        String num2 = input.nextLine();
        int intNum1 = Integer.parseInt(num1);
        int intNum2 = Integer.parseInt(num2);
        System.out.println("Num1 + Num2 = " + (intNum1 + intNum2));
        System.out.println("Num1 - Num2 = " + (intNum1 - intNum2));
        System.out.println("Num1 / Num2 = " + (intNum1 / intNum2));
        System.out.println("Num1 * Num2 = " + (intNum1 * intNum2));
        input.close();
    }
}
