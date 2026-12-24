import java.util.Scanner;

public class Bill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double price = sc.nextDouble();
        int quantity = sc.nextInt();
        double discount = sc.nextDouble();

        double total = price * quantity;
        double finalAmount = total - (total * discount / 100);

        System.out.println(finalAmount);

        sc.close();
    }
}