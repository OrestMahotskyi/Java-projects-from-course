import java.sql.SQLOutput;
import java.util.Scanner;

public class PracScan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //ex 1 .nextLine()
        //Умова:
        //Напишіть програму, яка запитує у користувача його ім'я та вітання, а потім виводить повідомлення у форматі:
        //"Привіт, [ім'я]! Як справи?"
        System.out.println("Please enter your name: ");
        String yourName = input.nextLine();
        System.out.println("Oh it's nice to see you " + yourName);
        //ex 2 .nextInt()
        //Напишіть програму, яка запитує у користувача його вік (ціле число)
        //і виводить кількість років до 100-річчя.
        System.out.println("===================================");
        System.out.println("Please enter your age ");
        int personAge = input.nextInt();
        if(personAge > 100) {
            System.out.println("bro you too old for java");

        } else {
            System.out.println("oh nice to see it");
        }
        System.out.println("oh my congratulation you have " + (100 - personAge) + " before you have 100 years");
        //ex 3 .nextDouble
        //Напишіть програму, яка запитує у користувача радіус кола (дробове число) і обчислює його площу за формулою:
        //Площа = Math.PI * радіус².
        //Результат вивести з округленням до 2 знаків після коми.
        System.out.println("=====================================");
        double P = 3.14;
        System.out.println("Hi please enter Radius to solve the area of round");
        double Radius = input.nextDouble();
        double area = P * (Radius * Radius);
        System.out.println("The area round is: " + area);

    }
}
