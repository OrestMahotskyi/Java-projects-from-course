public class Operators {
    public static void main(String[] args) {
        //first exersize
        int num1 = 10;
        int num2 = 11;
        int result = num1 + num2++;
//        System.out.println(result);
//        System.out.println(num2);
        int num3 = 20;
        result = num1 + ++num3;
//        System.out.println(num3);
//        System.out.println(result);
//        System.out.println(num3);

        //second exersize
        int decNum1 = 10;
        int decNum2 = 15;
        int decResult = decNum1 + --decNum2;
        System.out.println(decResult + "dec result --");
        System.out.println(decNum2 + "decNum2");
        decResult = decNum1-- + decNum2--;
        System.out.println(decResult + "dec result -- --");
    }
}
