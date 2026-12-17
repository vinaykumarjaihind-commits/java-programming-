
import java.util.Scanner;

public class Addanddiv {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number");
        double num1 = sc.nextDouble();

        System.out.println("Enter the second number");
        double num2 = sc.nextDouble();

        System.out.println("Enter the choice number");
        System.out.println("Enter 1 for addition");
        System.out.println("Enter 2 for division");

        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.println("The sum is " + (num1 + num2));
        }
        else if (ch == 2) {
            if (num2 == 0) {
                System.out.println("Zero divisor");
            }
            else {
                System.out.println("The division is " + (num1 / num2));
            }
        }
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
