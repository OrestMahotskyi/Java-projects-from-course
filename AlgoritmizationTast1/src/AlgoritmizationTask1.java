import java.util.Scanner;

public class AlgoritmizationTask1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int k = input.nextInt();
        int N = 15;
        int i = k;
        double S = 0;
        double S1 = 0;
        double S2 = 0;
        double S3 = 0;
        if(i > 15) {
            k = input.nextInt();
        }
        while (i < N) {
            S = Math.sin(i) / (1 + Math.cos(i));
            i++;
            if(i >= N) {
                System.out.println(S);
            }
        }
        do {
            S1 = Math.sin(i) / (1 + Math.cos(i));
            i++;
            if(i >= N) {
                System.out.println(S1);
            }
        } while(i < N);

        for (int g = i; g < N; g++) {
            S2 = Math.sin(g) / (1 + Math.cos(g));
            if(g >= N) {
                System.out.println(S3);
            }
        }

//        for() {
//
//        }
    }
}
