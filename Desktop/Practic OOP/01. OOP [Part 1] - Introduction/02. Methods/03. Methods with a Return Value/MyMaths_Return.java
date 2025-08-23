public class MyMaths_Return {
    public int add(int num1, int num2) {
        int sum = num1 + num2;
        return sum;
    }
    public int subtract(int num1, int num2) {
        int difference = num1 - num2;
        return difference;
    }

    public static void main(String[] args) {
        MyMaths_Return myMathsReturn = new MyMaths_Return();
        int result1 = myMathsReturn.add(10,10);
        int result2 = myMathsReturn.subtract(50,25);
        System.out.println(result1);
        System.out.println(result2);
    }
}
