import java.util.Scanner;

public class ArrayAboveMean{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;

        // Read n integers and calculate sum
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        // Calculate arithmetic mean
        double mean = (double) sum / n;

        // Count numbers strictly above the mean
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > mean) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}