import java.sql.SQLOutput;
import java.util.Timer;
import java.util.TimerTask;

public class ComparisonOperators {
    public static void main(String[] args) {
        // ==
//        Timer time = new Timer();
//        time.schedule(new TimerTask() {
//            @Override
//            public void run() {
//                System.out.println("waiting for the ball to be hit");
//                time.cancel();
//            }
//        }, 2000);
        int ball = 0;
        if(ball == 0) {
            ball++;
            System.out.println("try to got goal");
        }

        if(ball > 0) {
            System.out.println("my congratulation you win");
        }
        System.out.println("======================================");
        // !=
        int gameRockPaperScissors = 1;
        while(gameRockPaperScissors != 3) {
            gameRockPaperScissors++;
            System.out.println("Try again");
            if(gameRockPaperScissors == 3) {
                System.out.println("my congratulations you win");
            }
        }
        System.out.println("=================");

        // < && >
        int Bill = 500;
        int personMoney = 550;
        if(personMoney < Bill) {
            System.out.println("bro u need some money to pay bill");
        } else if (personMoney > Bill) {
            System.out.println("thanks for your paid!");
        }
        System.out.println("=================================");
        // <= && >=
        int moneyOrest = 500;
        int course = 600;
        while(moneyOrest <= course) {
            if(moneyOrest <= course) {
                System.out.println("Orest i will borrow you some money " + (moneyOrest+= 40));
            } else {
                System.out.println("Bro my congratulations you will buy this course");
            }
        }

    }
}
