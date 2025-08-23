public class MyMaths_NoOverloading {
    public void add(int num1, int num2) {
        int sum = num1 + num2;
        System.out.println(sum);
    }
    public void subtract(int num1, int num2) {
        int difference = num1 - num2;
        System.out.println(difference);
    }

    public static void main(String[] args) {
        MyMaths_NoOverloading myMathsNoOverloading = new MyMaths_NoOverloading();
        myMathsNoOverloading.add(10, 15);
        myMathsNoOverloading.subtract(10, -10);
    }
}
