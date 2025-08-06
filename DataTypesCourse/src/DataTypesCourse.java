import java.util.Scanner;

public class DataTypesCourse {
    public static void main(String[] args) {
        byte age = 18;
        short studentsCount = 500;
        int year = 2025;
        long worldPopulation = 8_000_000_000L;

        int weekDay;
        weekDay = 5; // Friday
        System.out.println("your age is " + age);
        System.out.println("Students Count = " + studentsCount);
        System.out.println("Now = " + year);
        System.out.println("Today world have = " +worldPopulation);
        System.out.println("Today is friday = " + weekDay);

        Scanner input = new Scanner(System.in);
        String number = input.nextLine();
        int plusNumber = Integer.parseInt(number);
        System.out.println(plusNumber + 5);
        year = 2077;
        System.out.println(year);
        worldPopulation = 2_000_000L;
        System.out.println(worldPopulation);
    }
}
