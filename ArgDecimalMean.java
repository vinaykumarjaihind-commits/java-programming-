public class ArgDecimalMean{
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("No numbers supplied");
            return;
        }

        double sum = 0;

        // Read and add command-line arguments
        for (int i = 0; i < args.length; i++) {
            double num = Double.parseDouble(args[i]);
            sum += num;
        }

        // Calculate mean
        double mean = sum / args.length;

        // Print sum and mean to two decimal places
        System.out.printf("Sum: %.2f%n", sum);
        System.out.printf("Mean: %.2f%n", mean);
    }
}