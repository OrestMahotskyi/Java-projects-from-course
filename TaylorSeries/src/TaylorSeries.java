import java.util.Scanner;

public class TaylorSeries {

    // Метод для обчислення суми ряду
    static double S(double x, double eps, int[] nRef) {
        int n = 0;
        double a = 1;
        double s = a;

        do {
            n++;
            a = A(x, n, a); // Рекурсивне обчислення наступного члена ряду
            s += a;
        } while (Math.abs(a) >= eps);

        nRef[0] = n; // Повертаємо n через масив
        return s;
    }

    // Метод для обчислення наступного члена ряду
    static double A(double x, int n, double a) {
        double R = x / n; // ← Замінити згідно твого варіанту!
        a *= R;
        return a;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("xp = ");
        double xp = input.nextDouble();

        System.out.print("xk = ");
        double xk = input.nextDouble();

        System.out.print("dx = ");
        double dx = input.nextDouble();

        System.out.print("eps = ");
        double eps = input.nextDouble();

        System.out.println("----------------------------------------------------");
        System.out.printf("| %7s | %10s | %10s | %5s |\n", "x", "exp(x)", "S", "n");
        System.out.println("----------------------------------------------------");

        double x = xp;
        while (x <= xk + 1e-10) {
            int[] nRef = new int[1]; // Обгортка для n
            double s = S(x, eps, nRef);
            System.out.printf("| %7.2f | %10.5f | %10.5f | %5d |\n", x, Math.exp(x), s, nRef[0]);
            x += dx;
        }

        System.out.println("----------------------------------------------------");
    }
}
