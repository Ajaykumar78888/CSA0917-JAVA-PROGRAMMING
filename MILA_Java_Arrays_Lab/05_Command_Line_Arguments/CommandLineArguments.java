public class CommandLineArguments {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide command-line arguments.");
            return;
        }

        System.out.println("Arguments received:");
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + i + ": " + args[i]);
        }
    }
}
