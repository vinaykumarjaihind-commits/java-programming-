import java.util.Scanner;

public class Rectangleareaperi{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double length = sc.nextDouble();
        double width = sc.nextDouble();

        double area = length * width;
        double perimeter = 2 * (length + width);

        System.out.println(area);
        System.out.println(perimeter);

        sc.close();
    }
}