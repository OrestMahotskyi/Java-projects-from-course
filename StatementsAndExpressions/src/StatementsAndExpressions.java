public class StatementsAndExpressions {
    public static void main(String[] args) {
        //exersize 1
        double distance = 150.0;
        double time = 2.7;
        double speed = distance / time;
        System.out.println(speed);

        //exersize 2
        int orange = 15;
        int apples = 30;
        String fruitMarket = (orange + apples > 10) ?
                "You have a lot of fruits" :
                "you don't have anought food";
        System.out.println(fruitMarket);

        //exersize 3
        int bankBallance = 500;
        bankBallance -= 50;
        System.out.println("This is your bill in bank : " + bankBallance + " $" );


        //exersize 4
        int score = 0;
        score++;
        if(score > 0) {
            System.out.println("your score higher than 0 you win");
        } else {
            System.out.println("Oh no u lose:(");
        }
    }
}
