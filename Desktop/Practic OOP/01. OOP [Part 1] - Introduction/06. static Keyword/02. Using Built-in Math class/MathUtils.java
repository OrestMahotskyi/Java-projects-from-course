public class MathUtils {
    public static double squareRoot(double num) {
        return Math.sqrt(num);
    }
    public static double powerOf(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    public static double randomNum(int upperlimit) {
        return Math.floor(Math.random()* upperlimit);
    }
}
