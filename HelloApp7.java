public class HelloApp {

    public static void main(String[] args) {

        // No arguments
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Join all names
        String names = String.join(", ", args);

        // Print output
        System.out.println("Hello, " + names + "!");
    }
}