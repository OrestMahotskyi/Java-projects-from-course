import java.util.Scanner;

public class PracWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //ex1

//        System.out.println("Enter N:");
//        int n = input.nextInt();
//        int counter = 1;
//        while (counter <= n) {
//            System.out.println(counter);
//            counter++;
//        }
        //ex2
//        System.out.println("Enter N:");
//        int N = input.nextInt();
//        int i = 1;
//        int sum = 0;
//
//        while (i <= N) {
//            sum += i;
//            i++;
//        }
//
//        System.out.println("Sum = " + sum);

        //ex3
//        input.nextLine();
//        String something = input.nextLine();
//        while(!something.equals("exit")) {
//            System.out.println("u wrote:" + something);
//            something = input.nextLine();
//        }
        //ex4
//        int d = 100;
//        while(d > 0) {
//            if(d % 7 == 0 && d % 13 ==0) {
//                System.out.println(d);
//                break;
//            } else {
//                d--;
//                System.out.println(d);
//            }
//        }
        //ex5
//        int evenSkip = input.nextInt();
//        int g = 0;
//        while(g < evenSkip) {
//
//            if(g % 2 != 0) {
//                ++g;
//                continue;
//
//            } else {
//                ++g;
//            }
//            System.out.println(g);
//        }
        //ex6
//        int guessNum = (int) (Math.random() * 10) + 1; // щоб від 1 до 10
//        int guyGuess;
//
//        do {
//            System.out.print("Guess a number (1–10): ");
//            guyGuess = input.nextInt();
//
//            if (guyGuess == guessNum) {
//                System.out.println("🎉 Вгадали!");
//                break;
//            } else if (guyGuess < guessNum) {
//                System.out.println("📉 Більше");
//            } else {
//                System.out.println("📈 Менше");
//            }
//        } while (true);
        //ex7
        //7. Парольна перевірка
        //📥 Просимо ввести пароль, поки не буде "java123"
        //📤 "Wrong password" або "Access granted!"
        //📌 Приклад:Enter password: 1111 → Wrong
        //Enter password: java123 → Access granted!
//        String Password = input.nextLine();
//        do {
//            if(Password.equals("java123")) {
//                System.out.println("my congratulations you won");
//                break;
//            } else {
//                Password = input.nextLine();
//            }
//        } while (!(Password.equals("java123")));
        //ex8. Меню з діями
        //📥 Відображає меню:
        //1. Say Hello
        //2. Say Bye
        //3. Exit
        //📤 Виконує дію. Працює, поки не обрали 3.
        //1 → Hello!
        //2 → Bye!
        //3 → Програма завершується
//        int choice;
//        do {
//            System.out.println("1. Say Hello");
//            System.out.println("2. Say Bye");
//            System.out.println("3. Exit");
//            choice = input.nextInt();
//
//            switch (choice) {
//                case 1 -> System.out.println("Hello!");
//                case 2 -> System.out.println("Bye!");
//                case 3 -> System.out.println("Завершення...");
//                default -> System.out.println("Невідома команда");
//            }
//        } while (choice != 3);
        //ex9. [break] — Числа до від’ємного
        //📥 Ввід чисел
        //📤 You entered: ...
        //📤 Якщо < 0 — вийти
        //📌 Приклад:
        //5 → You entered: 5
        //3 → You entered: 3
        //-2 → <вихід>
//        int enterNum = input.nextInt();
//        do {
//            if(enterNum > 0) {
//                System.out.println(enterNum);
//                enterNum = input.nextInt();
//            } else {
//                System.out.println(enterNum);
//                break;
//            }
//        } while(enterNum > 0) ;
//        //ex10 10. [continue] — Пропускаємо короткі слова
//        //📥 Ввід слів
//        //📤 Якщо слово < 4 букв → пропускаємо
//        //📤 Інакше → "Long word: <word>"
//        //📌 Приклад:
//        //hi → skip
//        //longword → Long word: longword
//        //stop → <вихід>
//        //🧠 word.length() < 4 → continue;
//        String word = input.nextLine();
//        do {
//            if(word.length() < 4) {
//                word = input.nextLine();
//                continue;
//            } else {
//                System.out.println(word);
//                word = input.nextLine();
//            }
//        } while (!(word.equals("stop")));

        //ex11. Таблиця множення для числа
        //📥 Ввід: n
        //📤 n * 1 = ... до n * 10 = ...
        //📌 Приклад:
        //Enter: 3
        //3 * 1 = 3
        //...
        //3 * 10 = 30
//        int n = input.nextInt();
//        for (int i = 1; i<= 10; i++) {
//            int newNum = n * i;
//            System.out.println(n + " * " + i + " = " + newNum);
//        }
//        input.close();

        //ex12 Факторіал
        //📥 Ввід: n
        //📤 Вивід: n!
        //📌 Приклад:
        //Enter: 5 → 120
        //🧠 for (int i = 1; i <= n; i++) result *= i;
//        int result = 1;
//        int n = input.nextInt();
//        if(n < 0) {
//            n = input.nextInt();
//        }
//        for(int i = 1; i <= n; i++) {
//            result *= i;
//            System.out.println(result);
//        }
        //ex13. Прямокутник з зірок
        //📥 Ввід: ширина w, висота h
        //📤 h рядків, кожен з w зірочок
        //📌 Приклад:
        //Enter w: 4
        //Enter h: 2
        //****
        //****
        //🧠 вкладений цикл: один по рядках, один по ширині
//        int w = input.nextInt();
//        int h = input.nextInt();
//        for(int row = 0; row < h; row++) { //висота
//            for(int col = 0; col < w; col++) { //довжина
//                System.out.print("*");
//            }
//            System.out.println();
//        }

        //ex14[break] Перший дільник > 1
        //📥 Ввід: n
        //📤 Найменший дільник (крім 1)
        //📌 Приклад:
        //Enter: 15 → 3
        //Enter: 17 → 17
        //🧠 for (int i = 2; i <= n; i++) if(n % i == 0) break;
        int n = input.nextInt();
        for(int i = 2; i <= n; i++) {
            if(n % i == 0) {
                System.out.println(i);
                break;
            }
        }
        //ex15 15. [continue] Пропустити кратні 3 або 5
        //📥 Ввід: N
        //📤 Вивід: всі числа від 1 до N, які не кратні 3 і не 5
        //📌 Приклад:
        //Enter N: 10
        //1
        //2
        //4
        //7
        //8
        //🧠 if (i % 3 == 0 || i % 5 == 0) continue;
        int num = input.nextInt();
        for (int i = 0; i <= num; i++) {
            if(i % 3 == 0 || i % 5 == 0) {
                continue;
            } else {
                System.out.println(i);
            }
        }
        input.close();
    }
}
