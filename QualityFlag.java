import java.util.Scanner;

public class QualityFlag{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int missing = sc.nextInt();
        int total = sc.nextInt();

        if (total <= 0 || missing < 0 || missing > total) {
            System.out.println("Invalid");
        }
        else if ((double) missing / total >= 0.1) {
            System.out.println("Review");
        }
        else {
            System.out.println("OK");
        }

        sc.close();
    }
}