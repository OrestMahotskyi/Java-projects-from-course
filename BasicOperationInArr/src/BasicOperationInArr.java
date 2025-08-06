import java.lang.classfile.instruction.NewMultiArrayInstruction;
import java.util.Scanner;

public class BasicOperationInArr {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//
//        // 1. Запитуємо розмір
//        System.out.print("Enter array size: ");
//        int size = input.nextInt();
//
//        // 2. Створюємо масив
//        int[] numbers = new int[size];
//
//        // 3. Заповнюємо масив
//        System.out.println("Enter " + size + " numbers:");
//        for (int i = 0; i < size; i++) {
//            numbers[i] = input.nextInt();
//        }
//
//        // 4. Виводимо числа > 10
//        System.out.println("Numbers > 10:");
//        for (int i = 0; i < size; i++) {
//            if (numbers[i] > 10) {
//                System.out.println(numbers[i]);
//            }
//        }
        //🔹 Задача 8:
        //Переверни масив. Тобто: [1,2,3] → [3,2,1].
//        int[] arr = {1, 2, 3};
//        int[] NewArr = new int[arr.length];
//        int g = 0;
//        for(int i = arr.length - 1; i >= 0; i--) {
//            NewArr[g] = arr[i];
//            System.out.println(NewArr[g]);
//        }



        //🔹 Задача 9 (опціонально):
        //Порахуй, скільки однакових значень є у масиві (наприклад, скільки разів зустрічається число 5).

        int[] arr = {1, 5, 3, 5, 15, 5};
        int[] NewArr = new int[arr.length];
        int g = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 5) {
                g++;
            } else {
                continue;
            }
            System.out.println("Number 5 has: " + g + " times in array") ;
        }

        input.close();
    }
}
