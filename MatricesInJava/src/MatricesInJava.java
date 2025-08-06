import java.util.Arrays;
import java.util.Scanner;

public class MatricesInJava {
    public static int[] addX(int n, int arr[], int x)
    { //взяв з інету для 4 задачі
        int newarr[] = new int[n + 1];
        // insert the elements from
        // the old array into the new array
        // insert all elements till n
        // then insert x at n+1
        for (int i = 0; i < n; i++)
            newarr[i] = arr[i];
        newarr[n] = x;
        return newarr;
    }
    public static void main(String[] args) {
        //🔷 2. Вивід матриці у вигляді таблиці
        //📥 Ввід: 2D-масив
        //📤 Вивід: числа по рядках
        //📌 Приклад:
        //1 2 3
        //4 5 6
//        int[][] matrix = {
//                {1, 2, 3},
//                {4, 5, 6}
//        };
//        for(int row = 0; row < matrix.length; row++) {
//            for(int col = 0; col < matrix[row].length; col++) {
//                System.out.print(matrix[row][col] + " ");
//            }
//            System.out.println();
        //🔷 1. Сума елементів матриці
        //📥 Ввід: готовий 2D-масив
        //📤 Вивід: сума всіх чисел
        //📌 Приклад:
        //int[][] matrix = {
        //    {1, 2, 3},
        //    {4, 5, 6}
        //};
        //✅ Очікуваний результат: 21
//        int[][] matrix = {
//                {1, 2, 3},
//                {4, 5, 6}
//        };
//        int sum = 0;
//        for(int row = 0; row < matrix.length; row++) {
//            for(int col = 0; col < matrix[row].length; col++) {
//                sum += matrix[row][col];
//            }
//        }
//        System.out.println(sum);
        //🔷 3. Пошук максимального елемента в 2D-масиві
        //📥 Ввід: готовий масив
        //📤 Вивід: найбільше число з усіх рядків і колонок
//        int theBiggestNumInArray = 0;
//        int[][] matrix = {
//                {1,2,3},
//                {4,5,6}
//        };
//        for(int row = 0; row < matrix.length; row++) {
//            for(int col = 0; col < matrix[row].length; col++) {
//                if(theBiggestNumInArray <= matrix[row][col]) {
//                    theBiggestNumInArray = matrix[row][col];
//                } else {
//                    continue;
//                }
//            }
        //    System.out.println(theBiggestNumInArray);
//        }
        //🔷 4. Вивід елементів головної діагоналі
        //📥 Ввід: квадратний масив (n x n)
        //📤 Вивід: лише ті числа, які лежать на головній діагоналі
        //📌 Приклад:
        //1 2 3
        //4 5 6
        //7 8 9
        //✅ Результат: 1 5 9
//        int[] array = new int [3];
//        int x = 0;
//        int y = 0;
//        int i = 0;
//        int [][] matrix = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
//        for (int row = 0; row < matrix.length; row++) {
//            for(int col = 0; col < matrix[row].length; col++) {
//                if(matrix[x][y] == matrix[row][col] ) {
//                    x++;
//                    y++;
//                    i++;
//                    array = addX(i, array, matrix[row][col]);
//                    System.out.println(Arrays.toString(array));//toString написав редактор бо рекомендував
//                } else {
//                    continue;
//                }
//            }

        //}
        //🔷 5. Створити масив із введенням користувача
        //📥 Запитати в користувача rows і cols, дати йому ввести всі числа
        //📤 Вивести отриманий масив таблицею
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();
        int[][] userMatrix = new int[rows][cols];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("Enter element at [%d][%d]: ", i, j);
                userMatrix[i][j] = scanner.nextInt();
            }
        }
        scanner.close();
    }
}
