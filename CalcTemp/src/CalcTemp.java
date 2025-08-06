import java.util.Scanner;

public class CalcTemp {
    public static void main(String[] args) {
        System.out.print("Please enter the temperature in Celsius: ");
        Scanner temp = new Scanner(System.in);
        String celsium = temp.nextLine();
        int intCelsium = Integer.parseInt(celsium);
        int F = intCelsium * 9/5 + 32;
        System.out.println(celsium + " if we convert this variable to Fahrenheit it will be " + F);
        temp.close();
    }
}
