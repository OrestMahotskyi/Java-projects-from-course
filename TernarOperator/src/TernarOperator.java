public class TernarOperator {
    public static void main(String[] args) {
        // ? x : y
        double numberUser = 17;
        boolean doesItEven;
        doesItEven = ((numberUser % 2) == 0) ? true : false;
        System.out.println(doesItEven);
        System.out.println("=========================");

        // ? x : y
        int a = 10;
        int b = 15;
        double result = a > b ? a : b;
        System.out.println("Biggest value is:" + result);
    }
}
