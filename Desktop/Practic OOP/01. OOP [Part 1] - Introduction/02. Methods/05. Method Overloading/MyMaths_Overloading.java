public class MyMaths_Overloading {
    public int add(int num1, int num2) {
        return num1 + num2;
    }
    public double add(double num1, int num2) {
        return num1 + num2;
    }

    public static void main(String[] args) {
        MyMaths_Overloading myMathsOverloading = new MyMaths_Overloading();
        int result = myMathsOverloading.add(10,3);
        double result1 = myMathsOverloading.add(10.5, 3);
        System.out.println(result1);
        System.out.println(result);

    }
}
