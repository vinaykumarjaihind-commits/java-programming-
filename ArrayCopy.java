import java.util.Scanner;

public class ArrayCopy{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] a = new int[1000];
        int[] b = new int[1000];

        // Read n integers
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Make an independent copy using a loop
        for (int i = 0; i < n; i++) {
            b[i] = a[i];
        }

        // Print the copied array
        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }

        sc.close();
    }
}