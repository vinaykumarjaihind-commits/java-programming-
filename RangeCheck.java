import java.util.Scanner;

public class RangeCheck{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int score = sc.nextInt();

        boolean result = score >= 0 && score <= 100;

        System.out.println(result);

        sc.close();
    }
}