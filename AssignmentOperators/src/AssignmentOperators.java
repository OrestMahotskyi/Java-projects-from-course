import java.util.Scanner;

public class AssignmentOperators {
    public static void main(String[] args) {
        // +=
        int Train = 3;
        while(Train < 10) {
            if(Train < 10) {
                Train+= 2;
                System.out.println("One train is coming now we have: " + Train);
            } else {
                System.out.println("Error");
            }
            if (Train >= 10) {
                System.out.println("Train is ready to depart.");
            }
        }
        System.out.println("=====================");
        // -=
        int credit = 5000;
        int personMoney = 15000;
        while(credit != 0) {
            credit -= 1000;
            System.out.println("you give a creditor 1000$ now your bill have: " + (personMoney -= 1000));
            if(credit <= 0) {
                System.out.println("credit paid you will be free");
            }
        }
        System.out.println("===========================");

        // *=
        int num = 10;
        int multiply = 10;
        System.out.println("what we will get if we multiply one num to other: " + (multiply *= num));
        System.out.println("======================");
        // /=
        int markFromMath = 3;
        int markFromUkrainianLang = 3;
        int markFromOOP = 4;
        int markFromPKR = 4;
        int markFromPhysics = 3;
        int markFromPhysicalCulture = 3;
        int markFromEnglishLang = 4;
        double averageValue = markFromEnglishLang + markFromMath + markFromOOP + markFromPhysics + markFromPKR + markFromPhysicalCulture + markFromUkrainianLang;
        System.out.println("your average mark is:" + (averageValue /= 7));
        // %=
        Scanner scan = new Scanner(System.in);
        String enterNum1 = scan.nextLine();
        String enterNum2 = scan.nextLine();
        int num1 = Integer.parseInt(enterNum1);
        int num2 = Integer.parseInt(enterNum2);
        System.out.println("What we will have if we got % of dividing num1 to num2 :" + (num1 %= num2));

    }
}
