public class MyMaths_Main {
    public static void main(String[] args) {
        MyMaths myMaths = new MyMaths();
        myMaths.add(10,2);
        myMaths.add(-1,2);
        myMaths.add(15,-2);
        myMaths.add(-10,-2);
        myMaths.subtract(-10, 10);
        myMaths.subtract(-10, 0);
        myMaths.subtract(-10, -1);
        myMaths.subtract(110, 10);
    }
}
