import java.util.Scanner;

public class CalcUsingSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введіть перше число: ");
        double num1 = input.nextDouble();
        System.out.print("Введіть операцію (+, -, *, /): ");
        char operator = input.next().charAt(0);
        System.out.print("Введіть друге число: ");
        double num2 = input.nextDouble();
        double result;
        Double calc = switch (operator) {
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '/' -> result = num1 / num2;
            case '*' -> result = num1 * num2;
            default -> 0.0;
        };
        System.out.println(calc);

    }
}
