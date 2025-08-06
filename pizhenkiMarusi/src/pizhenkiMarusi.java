import java.util.Random;
import java.util.Scanner;

public class PizhenkiMarusi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int x = input.nextInt();
        int[] cookies = new int[x];
        for (int i = 0; i < x; i++) {
            cookies[i] = random.nextInt(100) + 1; // від 1 до 100 включно
        }
        for (int number : cookies) {
            System.out.print(number + " "); //працює
        }
//        for(int c = 0; c < cookies.length - 1; c++) {
//            System.out.print(cookies[c] + " ");
//        }
        int sum = 0;
        for (int c : cookies) {
            sum += (c - 1);
        }
        System.out.println("\nTotal cookies Marichka can eat: " + sum);

    }
}
