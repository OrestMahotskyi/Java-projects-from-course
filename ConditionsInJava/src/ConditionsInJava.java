import javax.crypto.spec.PSource;
import java.util.Scanner;

public class ConditionsInJava {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //ex1🟢 Задача 1 — простий if
        //Ввід: ціле число
        //Вивід: якщо воно більше за 0 — вивести "Positive"
        System.out.println("Please enter your number");
        int num = input.nextInt();
        if(num > 0) {
            System.out.println("Positive");
        }
        System.out.println("==================================");
        //ex2🟢 Задача 2 — if без else
        //Ввід: вік користувача
        //Вивід: якщо менше 18 — вивести "You are not adult"
        //(нічого не виводимо, якщо >= 18)
        System.out.println("Please enter your age");
        int agePerson = input.nextInt();
        if(agePerson < 18) {
            System.out.println("You are not adult");
        }
        System.out.println("==============================");
        //ex3🟡 Задача 3 — if-else
        //Ввід: ціле число
        //Вивід: "Even" або "Odd"
        //
        //Підказка: x % 2 == 0 → парне
        System.out.println("Please enter number");
        int posNum = input.nextInt();
        if (posNum % 2 != 0) {
            System.out.println("This number is odd number");
        } else {
            System.out.println("Even number");
        }
        System.out.println("==================================");
        //ex4 🟡 Задача 4 — if-else-if
        //Ввід: оцінка від 0 до 100
        //Вивід:
        //
        //90–100: A
        //
        //80–89: B
        //
        //70–79: C
        //
        //менше 70: F
        System.out.println("Please enter your mark");
        int mark = input.nextInt();
        if(mark < 70) {
            System.out.println("Bro u need to study better");
        } else if (mark >= 70 && mark <= 79) {
            System.out.println("My congratulation you got mark \"C\" but you still try to be better");
        } else if (mark >= 80 && mark <= 89) {
            System.out.println("woow bro u got mark \"B\"");
        } else if (mark >= 90 && mark <= 100) {
            System.out.println("Bro did u have depression? you got mark \"A\"");
        }
        System.out.println("================================");
        //ex5 🟡 Задача 5 — вкладений if-else
        //Ввід: імʼя користувача й пароль
        //Очікувані значення: "admin" і "1234"
        //Вивід:
        //
        //якщо імʼя і пароль правильні → "Welcome, admin!"
        //
        //якщо імʼя вірне, а пароль — ні → "Wrong password"
        //
        //інакше → "Unknown user"
        System.out.println("Please enter your username and password: ");
        input.nextLine();
        String userName = input.nextLine();
        String userPassword = input.nextLine();

        if(userName.equals("admin") && userPassword.equals("1234")) {
            System.out.println("Welcome, admin!");
        } else if (!userName.equals("admin")) {
            System.out.println("Please enter correct username");
        } else if (!userPassword.equals("1234")) {
            System.out.println("Please enter correct password");
        }
        System.out.println("=================================");
        //🔴 Задача 6 — switch
        //Ввід: число від 1 до 7
        //Вивід: день тижня
        //
        //rust
        //Копіювати
        //Редагувати
        //1 -> Monday
        //2 -> Tuesday
        //...
        //7 -> Sunday
        int dayWeek = input.nextInt();
        String week = switch(dayWeek) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "i don't know ";
        };
        System.out.println(week);
        System.out.println("===========================");
        //🔴 Задача 7 — switch -> новий стиль
        //Ввід: число від 1 до 5
        //Вивід: оцінка словами
        //Копіювати
        //Редагувати
        //5 -> Excellent
        //4 -> Good
        //3 -> Satisfactory
        //2 -> Poor
        //1 -> Fail
        int mark1 = input.nextInt();
        String markCheck = switch(mark1) {
            case 1 -> "Fail";
            case 2 -> "Poor";
            case 3 -> "Satisfactory";
            case 4 -> "Good";
            case 5 -> "Excellent";
            default -> "u set wrong mark";
        };
        System.out.println(markCheck);
        System.out.println("=======================");
        //🔴 Задача 8 — switch з yield
        //Ввід: країна
        //Вивід: континент
        //Використай switch (country) -> { case ... -> { yield "Europe"; } }
        //Наприклад:
        //rust
        //Ukraine -> Europe
        //Japan -> Asia
        //USA -> North America
        System.out.println("enter country name: ");
        input.nextLine();
        String country = input.nextLine();
        String continent = switch (country) {
            case "Ukraine" -> {
                yield "Europe";
            }
            case "Japan" -> "Asia";
            case "USA" -> "North America";
            default -> "Nothing";
        };
        System.out.println(continent);
        input.close();
    }
}
