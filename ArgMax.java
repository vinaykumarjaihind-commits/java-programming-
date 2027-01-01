public class ArgMax{
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("No numbers supplied");
            return;
        }

        int largest = Integer.parseInt(args[0]);

        for (int i = 1; i < args.length; i++) {
            int num = Integer.parseInt(args[i]);

            if (num > largest) {
                largest = num;
            }
        }

        System.out.println(largest);
    }
}