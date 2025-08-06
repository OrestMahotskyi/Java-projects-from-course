import java.util.Scanner;

public class LABFiveDotFour {
    static double s0(double i, double k) { //1) обчислення здійснюються на рекурсивному спуску, значення параметра в
                                    //рекурсивних викликах – спадає;
        double s = 0;
        for(i = k; k <= 15; i++) {
            s += Math.cos(i) /(1 + (Math.sin(i)*Math.sin(i)));
        }
        return s;
    }
    static double s1(double i, double k) {
        if(i > 15) {
            return 0;
        } else {
            return Math.cos(i) /(1 + (Math.sin(i)*Math.sin(i)));
        }
    }
    static double s2(double i, double k) {
        if(i < k) {
            return 0;
        } else {
            return Math.cos(i) /(1 + (Math.sin(i)*Math.sin(i)));
        }
    }
    static double s3(double i, double k) {
        double result = Math.cos(i) /(1 + (Math.sin(i)*Math.sin(i)));
        if(i >= 15) {
            return result;
        } else {
            return s3(i, k);
        }
    }
    static double s4(double i, double k) {
        double result = Math.cos(i) /(1 + (Math.sin(i)*Math.sin(i)));
        if(i >= 15) {
            return result;
        } else {
            return s3(i-1, k);
        }
    }

    public static void main(String[] args) {
        //1) обчислення здійснюються на рекурсивному спуску, значення параметра в
        //рекурсивних викликах – спадає;
        //2) обчислення здійснюються на рекурсивному спуску, значення параметра в
        //рекурсивних викликах – зростає;
        //3) обчислення здійснюються на рекурсивному підйомі, значення параметра в
        //рекурсивних викликах – спадає;
        //4) обчислення здійснюються на рекурсивному підйомі, значення параметра в
        //рекурсивних викликах – зростає;
        //80
        //5) обчислення здійснюється ітераційним способом (для контролю правильності
        //рекурсивних способів).
        Scanner input = new Scanner(System.in);
        double i = input.nextDouble();
        double k = input.nextDouble();
        System.out.println(s0(i, k));
        System.out.println(s1(i, k));
        System.out.println(s2(i, k));
        System.out.println(s3(i, k));
        System.out.println(s4(i, k));
    }
}
