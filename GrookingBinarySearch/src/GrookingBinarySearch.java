import java.util.Random;
import java.util.Scanner;

public class GrookingBinarySearch {
    public static int getRandomNumber(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    public static void main(String[] args) {
        int min = 1;
        int max = 100;
        int target = getRandomNumber(min, max);
        int low = min;
        int high = max;
        int guess;
        int attempts = 0;

        System.out.println("Комп'ютер загадав число від 1 до 100.");
        System.out.println("Спробуємо вгадати його за допомогою бінарного пошуку...");

        while (low <= high) {
            guess = (low + high) / 2;
            attempts++;

            if (guess == target) {
                System.out.println("✅ Вгадали число: " + guess);
                System.out.println("🔁 Кількість спроб: " + attempts);
                break;
            } else if (guess < target) {
                System.out.println("🔼 " + guess + " — замало");
                low = guess + 1;
            } else {
                System.out.println("🔽 " + guess + " — забагато");
                high = guess - 1;
            }
        }
    }
}
