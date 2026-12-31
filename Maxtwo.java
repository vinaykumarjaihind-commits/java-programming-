import java.util.Scanner;

public class Maxtwo {
    public static int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER THE FIRST NUMBER ");
        int a = sc.nextInt();

        System.out.println("ENTER THE SECOND NUMBER");
        int b = sc.nextInt();

        System.out.println("the maximum is " + max(a, b));

        sc.close();
    }
}
