public class CycleForEach {
    public static void main(String[] args) {
        //1. Вивід всіх елементів
        //📥 Масив: {3, 7, 1, 9}
        //📤 Вивести кожен елемент з нового рядка.
//        int[] array = {3, 7, 1, 9};
//        for(int idInArr : array) {
//            System.out.println(idInArr);
//        }
        //2. Підрахунок суми
        //📥 Масив: {5, 10, 15}
        //📤 Обчисли та виведи суму всіх елементів.
//        int[] sumArray = {5, 10, 15};
//        int sumOfEl = 0;
//        for(int sum : sumArray) {
//            sumOfEl += sum;
//            System.out.println(sumOfEl);
//        }
        //3. Підрахунок кількості парних
        //📥 Масив: {4, 3, 6, 1, 8}
        //📤 Виведи кількість парних чисел.
//        int[] EvenArray = {4, 3, 6, 1, 8};
//        for(int doesEven : EvenArray) {
//            if(doesEven % 2== 0) {
//                System.out.println(doesEven);
//            }
//        }
        //4. Конкатенація рядків
        //📥 Масив рядків: {"Java", "is", "fun"}
        //📤 З'єднай їх у єдину строку: "Java is fun"
//        String[] JavaArray = {"Java", "is", "fun"};
//        for (String res : JavaArray) {
//            System.out.print(res + " ");
//        }
        //5. Заміна парних чисел на 0
        //📥 Масив: {2, 5, 8, 3}
        //📤 Створи новий масив, у якому парні числа замінені на 0, решта — без змін.
        //📌 Після — виведи новий масив.
        //🔹 Підказка: for-each не змінює оригінальний масив, тож треба створити новий масив.
//        int[] evenArray = {2, 5, 8, 3};
//        int[] modifiedArray = new int[evenArray.length]; // Створюємо новий масив
//
//        int index = 0;
//        for (int num : evenArray) {
//            if (num % 2 == 0) {
//                modifiedArray[index] = 0;
//            } else {
//                modifiedArray[index] = num;
//            }
//            index++;
//        }
//
//        for (int val : modifiedArray) {
//            System.out.println(val);
//        }

        //6. Підрахунок входжень певного елемента
        //📥 Масив: {1, 2, 5, 3, 5, 7, 5}
        //📤 Порахуй, скільки разів число 5 зустрічається в масиві.
        int[] matrix = {1, 2, 5, 3, 5, 7, 5};
        int counter = 0;
        for(int ifFiveInArray : matrix) {
            if(ifFiveInArray == 5) {
                counter++;
                System.out.println(counter);
            } else {
                continue;
            }
        }
    }
}
