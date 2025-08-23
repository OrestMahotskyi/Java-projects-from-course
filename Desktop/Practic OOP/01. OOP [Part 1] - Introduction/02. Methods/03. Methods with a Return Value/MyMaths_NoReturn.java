public class MyMaths_NoReturn {
    public void add(int num1, int num2) {
        int sum = num1 + num2;
        System.out.println("Sum: "+ sum);
    }
    public void subtract(int num1, int num2) {
        int difference = num1 - num2;
        System.out.println("Subtract is: " + difference);
    }

    public static void main(String[] args) {
        MyMaths_NoReturn myMathsNoReturn = new MyMaths_NoReturn();
        myMathsNoReturn.add(10,20);
        myMathsNoReturn.subtract(10, 20);
    }

}
