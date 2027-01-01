public class ArgEchoReverse{
    public static void main(String[] args) {

        // Print command-line arguments in reverse order
        for (int i = args.length - 1; i >= 0; i--) {
            System.out.println(args[i]);
        }

    }
}