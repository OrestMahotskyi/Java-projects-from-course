import java.util.Scanner;

public class FirstTaskGpt {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please enter your name: ");
        String name = scan.nextLine();
        System.out.println("Your name is: " + name);
        System.out.println("Now please enter your age: ");
        String age = scan.nextLine();
        int intAge = Integer.parseInt(age);
        System.out.println("Oh my congratulation you have:" + intAge + "but you know after 5 years you will have:" + (intAge + 5));
        scan.close();
    }
}
