public class DypressoinTask {
    public static void main(String[] args) {
        //🧠 1. Числа навпаки
        //Ввід: ціле число
        //Вивід: це саме число, але цифри у зворотному порядку
        //🔹 123 → 321
//        int[] array = {1, 2, 3};
//        for(int i = (array.length - 1); i <= array.length; i--) {
//            if(i == -1) {
//                break;
//            }
//            System.out.print(array[i]);
//        }
        //🧠 2. Сума цифр у числі
        //Ввід: ціле число
        //Вивід: сума всіх його цифр
        //🔹 123 → 6
//        int[] plusArray = {1, 2, 3};
//        int sum = 0;
//        for(int i = 0; i< plusArray.length; i++) {
//            sum += plusArray[i];
//        }
//        System.out.println(sum);
        //🧠 3. Паліндром
        //Ввід: слово
        //Вивід: yes/no — чи є це слово паліндромом
        //🔹 "level" → yes, "java" → no
        //я незнаю що таке паліндром бо на озері немає інтернету тому просто зроблю цикл де можна перевіряти на слова

//        String inputWord = input.nextLine();
//        String reversedWord = "";
//        for(int i = inputWord.length() - 1; i >=0 ; i-- ) { //metod charAt start's from the end of word and move to first value in String
//            reversedWord += inputWord.charAt(i);
//        }
//        if (inputWord.equals(reversedWord)) {
//            System.out.println("my congratulation you have palindrom word");
//        } else {
//            System.out.println("oh no let my cry let me cry");
//        }
        //🧠 4. Підрахунок голосних у рядку
        //Ввід: рядок
        //Вивід: скільки голосних у ньому
        //🔹 "Hello world" →
//        int counter = 0;
//
//        System.out.println("Enter your text: ");
//        String howMnyVowels = input.nextLine().toLowerCase(); // Робимо все нижнім регістром
//
//        for(int i = 0; i < howMnyVowels.length(); i++) {
//            char c = howMnyVowels.charAt(i);
//            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
//                counter++;
//            }
//        }
//        System.out.println("Number of vowels: " + counter);
        //🧠 5. Мінімальне й максимальне число в масиві
        //Ввід: масив чисел
        //Вивід: min і max
        //🔹 {3, 6, 1, 9} → min: 1, max: 9
//        int[] array = {3, 6, 1, 9};
//        int min = array[0];
//        int max = array[0];
//
//        for (int i = 0; i<= array.length-1; i++) {
//            if(min < array[i]) {
//                min = array[i];
//            }
//            if(max > array[i]) {
//                max = array[i];
//            }
//
//        }
//        System.out.println("Min num is: " + min);
//        System.out.println("Max num is: " + max);
        //🧠 6. Створити рядок з масиву слів
        //Ввід: масив {"Java", "is", "awesome"}
        //Вивід: рядок "Java is awesome"
//        String[] array = {"Java", "is","awesome"};
//        String NewString;
//        int i = 0;
//        while(i != array.length) {
//            NewString = array[i] + " ";
//            i++;
//            System.out.print(NewString);
//        }

        //✨ 7. Гра «Вгадай число»
        //Ти загадуєш число.
        //Програма має його вгадати за допомогою бінарного пошуку.
        //Ти відповідаєш >, < або =, програма реагує.
//        int randomNum = (int)(Math.random() * 101);// from 0 to 100
        int randomNum = (int)(Math.random() * 101);
        System.out.println(randomNum);
        int min = 0;
        int max = 100;
        int guessNum;
        int attempts = 0;
        while (true) {
            guessNum = (max + min) / 2;
            attempts++;
            if(guessNum == randomNum) {
                System.out.println("my congratulation your number is: " + randomNum);
                System.out.println("you try to guess this num for:" + attempts + " attempts");
                break;
            }
            if(guessNum < randomNum) {
                min = guessNum + 1;
            }
            if (guessNum > randomNum) {
                max = guessNum -1;
            }

        }
    }
}
