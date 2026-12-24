import java.util.Scanner;

public class ThresholdCount{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0;

        for (int i = 1; i <= n; i++) {
            int score = sc.nextInt();

            if (score >= 60) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}