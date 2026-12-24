import java.util.Scanner;

public class Normalize{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double x = sc.nextDouble();
        double min = sc.nextDouble();
        double max = sc.nextDouble();

        double result = (x - min) / (max - min);

        System.out.println(result);

        sc.close();
    }
}